// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d3b extends ii0 {
    public static final d3b[] a0 = new d3b[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public k47 J;
    public long K;
    public ege L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final f3b R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public y2b W;
    public String X;
    public TL_account.inputSimInfo Y;
    public TL_account.inputSimStatus Z;
    public volatile boolean a;
    public boolean b;
    public volatile TL_account.simBindState c;
    public int d;
    public long e;
    public final ArrayList f;
    public int h;
    public String n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d3b(int i) {
        super(i);
        SerializedData serializedData;
        TL_account.simBindState TLdeserialize;
        String string;
        this.d = -1;
        this.f = new ArrayList();
        this.O = -1;
        this.Q = -1;
        this.R = new f3b(i);
        SharedPreferences z = z();
        this.a = z.getBoolean("simb_frozen", false);
        SerializedData serializedData2 = null;
        String string2 = z.getString("simb_state", null);
        if (string2 != null) {
            try {
                serializedData = new SerializedData(Base64.decode(string2, 0));
                try {
                    TLdeserialize = TL_account.simBindState.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        lk4.g(th, true);
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                        TLdeserialize = null;
                        this.c = TLdeserialize;
                        this.d = z.getInt("simb_anchor", -1);
                        this.e = z.getLong("simb_seq", 0L);
                        this.h = z.getInt("simb_last_report", 0);
                        this.r = z.getInt("simb_next_check_done", 0);
                        this.S = z.getString("simb_outcome", null);
                        this.T = z.getInt("simb_state_time", 0);
                        this.U = z.getString("simb_corr", null);
                        string = z.getString("simb_outbox", null);
                        if (string != null) {
                        }
                        if (this.a) {
                        }
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                serializedData = null;
            }
            this.c = TLdeserialize;
            this.d = z.getInt("simb_anchor", -1);
            this.e = z.getLong("simb_seq", 0L);
            this.h = z.getInt("simb_last_report", 0);
            this.r = z.getInt("simb_next_check_done", 0);
            this.S = z.getString("simb_outcome", null);
            this.T = z.getInt("simb_state_time", 0);
            this.U = z.getString("simb_corr", null);
            string = z.getString("simb_outbox", null);
            if (string != null) {
                try {
                    SerializedData serializedData3 = new SerializedData(Base64.decode(string, 0));
                    try {
                        int readInt32 = serializedData3.readInt32(true);
                        for (int i2 = 0; i2 < readInt32; i2++) {
                            this.f.add(TL_account.inputSimStatus.TLdeserialize(serializedData3, serializedData3.readInt32(true), true));
                        }
                        serializedData3.cleanup();
                    } catch (Throwable th3) {
                        th = th3;
                        serializedData2 = serializedData3;
                        try {
                            lk4.g(th, true);
                            this.f.clear();
                            if (this.a) {
                            }
                        } finally {
                            if (serializedData != null) {
                                serializedData.cleanup();
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (this.a) {
                return;
            }
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, true);
            return;
        }
        TLdeserialize = null;
        this.c = TLdeserialize;
        this.d = z.getInt("simb_anchor", -1);
        this.e = z.getLong("simb_seq", 0L);
        this.h = z.getInt("simb_last_report", 0);
        this.r = z.getInt("simb_next_check_done", 0);
        this.S = z.getString("simb_outcome", null);
        this.T = z.getInt("simb_state_time", 0);
        this.U = z.getString("simb_corr", null);
        string = z.getString("simb_outbox", null);
        if (string != null) {
        }
        if (this.a) {
        }
    }

    public static String C(TL_account.inputSimStatus inputsimstatus) {
        StringBuilder sb = new StringBuilder();
        sb.append(inputsimstatus.status);
        sb.append(':');
        sb.append(inputsimstatus.matched_subscription_id);
        sb.append(':');
        sb.append(inputsimstatus.ambiguous);
        sb.append(':');
        sb.append(inputsimstatus.active_subscription_count);
        ArrayList<TL_account.inputSimSlot> arrayList = inputsimstatus.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_account.inputSimSlot inputsimslot = arrayList.get(i);
                i++;
                TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                sb.append('/');
                sb.append(inputsimslot2.slot_index);
                sb.append(',');
                sb.append(inputsimslot2.subscription_id);
                sb.append(',');
                sb.append(inputsimslot2.number_readable);
                sb.append(',');
                sb.append(inputsimslot2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(TL_account.inputSimStatus inputsimstatus) {
        StringBuilder sb = new StringBuilder();
        sb.append(inputsimstatus.status);
        sb.append(" seq=");
        sb.append(inputsimstatus.seq);
        sb.append(" matched=");
        sb.append(inputsimstatus.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(inputsimstatus.ambiguous);
        sb.append(" count=");
        sb.append(inputsimstatus.active_subscription_count);
        ArrayList<TL_account.inputSimSlot> arrayList = inputsimstatus.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_account.inputSimSlot inputsimslot = arrayList.get(i);
                i++;
                TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                sb.append(" [slot ");
                sb.append(inputsimslot2.slot_index);
                sb.append(" sub=");
                sb.append(inputsimslot2.subscription_id);
                sb.append(" readable=");
                sb.append(inputsimslot2.number_readable);
                sb.append(" matches=");
                sb.append(inputsimslot2.number_matches);
                sb.append(" mcc=");
                sb.append(inputsimslot2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (inputsimstatus.env != null) {
            sb.append(" env wifi=");
            sb.append(inputsimstatus.env.wifi);
            sb.append(" cell=");
            sb.append(inputsimstatus.env.cellular);
            sb.append(" vpn=");
            sb.append(inputsimstatus.env.vpn);
            sb.append(" airplane=");
            sb.append(inputsimstatus.env.airplane);
        }
        return sb.toString();
    }

    public static String g(TL_account.simBindState simbindstate) {
        if (simbindstate == null) {
            return "null";
        }
        return "bound=" + simbindstate.bound + " primary=" + simbindstate.primary + " weak=" + simbindstate.weak + " required=" + simbindstate.required + " restricted=" + simbindstate.restricted + " limited=" + simbindstate.limited + " until=" + simbindstate.until_date + " prompt=" + simbindstate.prompt + " next_check=" + simbindstate.next_check + " last_seq=" + simbindstate.last_seq;
    }

    public static d3b n(int i) {
        d3b d3bVar;
        d3b[] d3bVarArr = a0;
        d3b d3bVar2 = d3bVarArr[i];
        if (d3bVar2 != null) {
            return d3bVar2;
        }
        synchronized (d3b.class) {
            d3bVar = d3bVarArr[i];
            if (d3bVar == null) {
                d3bVar = new d3b(i);
                d3bVarArr[i] = d3bVar;
            }
        }
        return d3bVar;
    }

    public static boolean o(int i) {
        return n(i).a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0048 -> B:15:0x004b). Please report as a decompilation issue!!! */
    public static void t() {
        if (c0) {
            return;
        }
        c0 = true;
        Context context = a.b;
        if (g3b.d(context)) {
            try {
                te.w(context, new st((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                lk4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    c3b c3bVar = new c3b();
                    c3bVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), c3bVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(c3bVar);
                    }
                }
            } catch (Throwable th2) {
                lk4.g(th2, true);
            }
        }
    }

    public final void A(sdc sdcVar) {
        if (sdcVar.state == null) {
            return;
        }
        Utilities.d.b(new oma((Object) this, (Object) sdcVar, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B() {
        int i;
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.prompt != null && !this.a && getMessagesController().r4.B.f) {
            n7c n7cVar = simbindstate.prompt;
            if (n7cVar == n7c.b) {
                if (!i3b.b(a.b)) {
                    i = 0;
                    if (g3b.e(a.b).b == 1) {
                        int f = getMessagesController().r4.E.f();
                        if ((this.M && i == 1) || getConnectionsManager().getCurrentTime() - z().getInt("simb_prompted", 0) >= f) {
                            return i;
                        }
                    }
                }
            } else if (n7cVar == n7c.a && !s()) {
                i = 1;
                if (g3b.e(a.b).b == 1) {
                }
            }
        }
        return -1;
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(simbindstate.getObjectSize());
            simbindstate.serializeToStream(serializedData);
            encodeToString = Base64.encodeToString(serializedData.toByteArray(), 2);
            serializedData.cleanup();
        }
        edit.putString("simb_state", encodeToString);
        edit.putInt("simb_anchor", this.d);
        edit.putInt("simb_last_report", this.h);
        edit.putInt("simb_next_check_done", this.r);
        edit.putString("simb_outcome", this.S);
        edit.putInt("simb_state_time", this.T);
        edit.putString("simb_corr", this.U);
        if (this.f.isEmpty()) {
            edit.remove("simb_outbox");
        } else {
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeInt32(this.f.size());
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((TL_account.inputSimStatus) obj).serializeToStream(serializedData2);
            }
            edit.putString("simb_outbox", Base64.encodeToString(serializedData2.toByteArray(), 2));
            serializedData2.cleanup();
        }
        edit.apply();
    }

    public final void E(long j, String str, boolean z) {
        if (this.J != null) {
            Utilities.d.a(this.J);
        }
        this.J = new k47((Object) this, (Object) str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            an.h3(new y2b(this, (byte) 4));
            if (z) {
                return;
            }
            v("unfrozen");
            an.h3(new y2b(this, (byte) 3));
        }
    }

    public final String a() {
        TLRPC.User f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(TLRPC.Updates updates, String str) {
        ArrayList z0 = wp7.z0(updates, sdc.class);
        if (!z0.isEmpty()) {
            c(((sdc) w50.g(1, z0)).state, str);
        }
        getMessagesController().f4(updates, false);
    }

    public final void c(TL_account.simBindState simbindstate, String str) {
        n7c n7cVar;
        int i;
        n7c n7cVar2 = n7c.c;
        StringBuilder p = g09.p("state from ", str, ": ");
        p.append(g(simbindstate));
        v(p.toString());
        TL_account.simBindState simbindstate2 = this.c;
        this.c = simbindstate;
        this.T = (int) (System.currentTimeMillis() / 1000);
        if (simbindstate.bound && simbindstate.primary) {
            an.h3(new i07((byte) 26));
        }
        if ((simbindstate2 != null && simbindstate2.primary && !simbindstate.primary) || !simbindstate.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (simbindstate.bound && simbindstate.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        an.h3(new y2b(this, (byte) 4));
        if (simbindstate.restricted != this.a) {
            F(simbindstate.restricted);
        }
        if (this.U != null && !this.a && !p() && (n7cVar = simbindstate.prompt) != n7c.a && n7cVar != n7c.b) {
            h("recovery", this.V ? "cleared_tap" : "cleared_auto", this.U);
            this.U = null;
            D();
        }
        boolean z = simbindstate2 != null && simbindstate2.prompt == n7cVar2;
        if (simbindstate.prompt == n7cVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        if (r()) {
            boolean z2 = "recovery".equals(str) || "permission_result".equals(str);
            if (z2 || e()) {
                h3b d = i3b.d(this.d, a.b, a());
                if (d.b) {
                    v("check (" + str + "): transitional SIM state");
                    int i = this.I;
                    this.I = i + 1;
                    if (i < 6) {
                        E(10000L, str, z);
                        return 0L;
                    }
                } else {
                    this.I = 0;
                    String C = C(d.a);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        TL_account.inputSimStatus inputsimstatus = d.a;
                        inputsimstatus.trigger = str;
                        inputsimstatus.seq = w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        this.n = C;
                        StringBuilder p = g09.p("check (", str, "): ");
                        p.append(f(inputsimstatus));
                        v(p.toString());
                        k(inputsimstatus, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return inputsimstatus.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        TL_account.simBindState simbindstate = this.c;
        if (getMessagesController().r4.B.f) {
            return true;
        }
        return simbindstate != null && simbindstate.required;
    }

    public final void h(String str, String str2, String str3) {
        f3b f3bVar = this.R;
        if (f3bVar.f()) {
            TL_account.inputSimBindDiagnosticEvent j = j(str);
            j.ui_event = str2;
            j.correlation_id = str3;
            f3bVar.a(j);
        }
    }

    public final void i(String str, String str2) {
        if (this.R.f()) {
            TL_account.inputSimBindDiagnosticEvent j = j("bind");
            j.correlation_id = str2;
            j.code_entry = str;
            if (!"none".equals(str)) {
                if (SmsReceiver.d) {
                    j.retriever_result = SmsReceiver.b;
                    j.retriever_error = SmsReceiver.c;
                } else {
                    j.retriever_result = "not_started";
                }
            }
            this.R.a(j);
        }
    }

    public final TL_account.inputSimBindDiagnosticEvent j(String str) {
        String str2;
        int i;
        String str3;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = new TL_account.inputSimBindDiagnosticEvent();
        inputsimbinddiagnosticevent.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        inputsimbinddiagnosticevent.trigger = str;
        String str4 = "other";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
            networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        } catch (Throwable unused) {
        }
        if (networkCapabilities == null) {
            str2 = "offline";
        } else if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) {
            str2 = "wifi";
        } else {
            if (networkCapabilities.hasTransport(0)) {
                str2 = "cellular";
            }
            str2 = "other";
        }
        inputsimbinddiagnosticevent.network = str2;
        inputsimbinddiagnosticevent.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        jd8 e = g3b.e(context);
        int[] iArr = new int[1];
        inputsimbinddiagnosticevent.subscriptions = g3b.f(context, iArr);
        inputsimbinddiagnosticevent.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        inputsimbinddiagnosticevent.active_subscription_count = iArr[0];
        inputsimbinddiagnosticevent.flags |= 10;
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null && simbindstate.bound && simbindstate.primary) {
            byte b = e.b;
            if (b != 1) {
                if (b == 2) {
                    str4 = "no_subscription";
                }
            } else if (((int[]) e.c).length != 0) {
                int i2 = this.d;
                str4 = i2 <= 0 ? "bound_missing" : e.b(i2) ? "bound_ready" : "different_subscription";
            } else if (Build.VERSION.SDK_INT < 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                str4 = "permission_missing";
            }
            inputsimbinddiagnosticevent.reason = str4;
            int i3 = this.d;
            inputsimbinddiagnosticevent.sim_changed = i3 > 0 && ((int[]) e.c).length > 0 && !e.b(i3);
        }
        byte b2 = e.b;
        inputsimbinddiagnosticevent.sim_present = b2 == 1;
        if (b2 == 1) {
            TL_account.inputSimInfo inputsiminfo = new TL_account.inputSimInfo();
            int i4 = this.d;
            int i5 = (i4 <= 0 || !e.b(i4)) ? -1 : this.d;
            if (i5 < 0) {
                int[] iArr2 = (int[]) e.c;
                if (iArr2.length == 1) {
                    i5 = iArr2[0];
                }
            }
            if (i5 > 0) {
                inputsiminfo.subscription_id = i5;
                inputsiminfo.flags |= 1;
            } else if (((int[]) e.c).length > 1) {
                inputsiminfo.ambiguous = true;
            }
            if (i5 > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr3 = (int[]) e.c;
                    if (i6 >= iArr3.length) {
                        str3 = null;
                        break;
                    }
                    if (iArr3[i6] == i5) {
                        str3 = ((String[]) e.d)[i6];
                        break;
                    }
                    i6++;
                }
            } else {
                str3 = (String) e.e;
            }
            inputsiminfo.carrier = str3;
            inputsimbinddiagnosticevent.sim = ((inputsiminfo.flags & 1) == 0 && !inputsiminfo.ambiguous && TextUtils.isEmpty(str3)) ? null : inputsiminfo;
        }
        int i7 = this.d;
        if (i7 > 0) {
            inputsimbinddiagnosticevent.local_bound_subscription_id = i7;
            inputsimbinddiagnosticevent.flags |= 64;
        }
        if (simbindstate != null && (i = this.T) > 0) {
            inputsimbinddiagnosticevent.cached_state_age_seconds = Math.max(0, Math.min(31536000, inputsimbinddiagnosticevent.client_date - i));
            inputsimbinddiagnosticevent.flags |= 512;
        }
        inputsimbinddiagnosticevent.last_server_outcome = this.S;
        return inputsimbinddiagnosticevent;
    }

    public final void k(TL_account.inputSimStatus inputsimstatus, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((TL_account.inputSimStatus) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(inputsimstatus);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, ege egeVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        an.h3(new cz1(egeVar, i, (byte) 5));
    }

    public final void m() {
        int currentTime;
        if (this.y) {
            return;
        }
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || (currentTime = getConnectionsManager().getCurrentTime()) < this.s || currentTime < this.w) {
            return;
        }
        this.y = true;
        TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) arrayList.get(0);
        esc escVar = new esc();
        escVar.status = inputsimstatus;
        getConnectionsManager().sendRequest(escVar, new tn7(this, inputsimstatus, (byte) 29), 2);
    }

    public final boolean p() {
        TL_account.simBindState simbindstate = this.c;
        return (simbindstate == null || !simbindstate.limited || this.a) ? false : true;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : getMessagesController().r4.D.f) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        TL_account.simBindState simbindstate = this.c;
        return simbindstate != null && simbindstate.bound && simbindstate.primary;
    }

    public final boolean s() {
        TL_account.simBindState simbindstate = this.c;
        return (simbindstate == null || !simbindstate.bound || simbindstate.primary) ? false : true;
    }

    public final void u(y2b y2bVar) {
        Utilities.d.b(new oma((Object) this, (Object) y2bVar, (byte) 20));
    }

    public final void v(String str) {
        if (z31.a) {
            lk4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        currentTimeMillis = j > 0 ? j + 1 : System.currentTimeMillis();
        TL_account.simBindState simbindstate = this.c;
        if (simbindstate != null) {
            long j2 = simbindstate.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new y2b(this, (byte) 11));
    }

    public final void y() {
        if (p() || B() >= 0) {
            an.h3(new y2b(this, (byte) 5));
        }
    }

    public final SharedPreferences z() {
        return wp7.w1(this.currentAccount).d4;
    }
}
