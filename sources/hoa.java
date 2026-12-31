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
import java.util.Set;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hoa extends jh0 {
    public static final hoa[] a0 = new hoa[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public pv6 J;
    public long K;
    public yjf L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final joa R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public coa W;
    public String X;
    public j6c Y;
    public l6c Z;
    public volatile boolean a;
    public boolean b;
    public volatile hfd c;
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
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hoa(int i) {
        super(i);
        SerializedData serializedData;
        hfd hfdVar;
        hfd hfdVar2;
        String string;
        SerializedData serializedData2;
        l6c l6cVar;
        this.d = -1;
        this.f = new ArrayList();
        this.O = -1;
        this.Q = -1;
        this.R = new joa(i);
        SharedPreferences z = z();
        this.a = z.getBoolean("simb_frozen", false);
        SerializedData serializedData3 = null;
        String string2 = z.getString("simb_state", null);
        if (string2 != null) {
            try {
                serializedData = new SerializedData(Base64.decode(string2, 0));
                try {
                    int readInt32 = serializedData.readInt32(true);
                    if (102119109 != readInt32) {
                        int i2 = hfd.a;
                        hfdVar = null;
                    } else {
                        hfdVar = new hfd();
                    }
                    hfdVar2 = (hfd) TLObject.TLdeserialize("account.simBindState", hfdVar, (InputSerializedData) serializedData, readInt32, true);
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        qe4.g(th, true);
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                        hfdVar2 = null;
                        this.c = hfdVar2;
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
            this.c = hfdVar2;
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
                    serializedData2 = new SerializedData(Base64.decode(string, 0));
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    int readInt322 = serializedData2.readInt32(true);
                    for (int i3 = 0; i3 < readInt322; i3++) {
                        ArrayList arrayList = this.f;
                        int readInt323 = serializedData2.readInt32(true);
                        if (-1093926184 != readInt323) {
                            int i4 = l6c.a;
                            l6cVar = null;
                        } else {
                            l6cVar = new l6c();
                        }
                        arrayList.add((l6c) TLObject.TLdeserialize("inputSimStatus", l6cVar, (InputSerializedData) serializedData2, readInt323, true));
                    }
                    serializedData2.cleanup();
                } catch (Throwable th4) {
                    th = th4;
                    serializedData3 = serializedData2;
                    try {
                        qe4.g(th, true);
                        this.f.clear();
                        if (this.a) {
                        }
                    } finally {
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                    }
                }
            }
            if (this.a) {
                return;
            }
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, true);
            return;
        }
        hfdVar2 = null;
        this.c = hfdVar2;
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

    public static String C(l6c l6cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(l6cVar.status);
        sb.append(':');
        sb.append(l6cVar.matched_subscription_id);
        sb.append(':');
        sb.append(l6cVar.ambiguous);
        sb.append(':');
        sb.append(l6cVar.active_subscription_count);
        ArrayList<k6c> arrayList = l6cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                k6c k6cVar = arrayList.get(i);
                i++;
                k6c k6cVar2 = k6cVar;
                sb.append('/');
                sb.append(k6cVar2.slot_index);
                sb.append(',');
                sb.append(k6cVar2.subscription_id);
                sb.append(',');
                sb.append(k6cVar2.number_readable);
                sb.append(',');
                sb.append(k6cVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(l6c l6cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(l6cVar.status);
        sb.append(" seq=");
        sb.append(l6cVar.seq);
        sb.append(" matched=");
        sb.append(l6cVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(l6cVar.ambiguous);
        sb.append(" count=");
        sb.append(l6cVar.active_subscription_count);
        ArrayList<k6c> arrayList = l6cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                k6c k6cVar = arrayList.get(i);
                i++;
                k6c k6cVar2 = k6cVar;
                sb.append(" [slot ");
                sb.append(k6cVar2.slot_index);
                sb.append(" sub=");
                sb.append(k6cVar2.subscription_id);
                sb.append(" readable=");
                sb.append(k6cVar2.number_readable);
                sb.append(" matches=");
                sb.append(k6cVar2.number_matches);
                sb.append(" mcc=");
                sb.append(k6cVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (l6cVar.env != null) {
            sb.append(" env wifi=");
            sb.append(l6cVar.env.wifi);
            sb.append(" cell=");
            sb.append(l6cVar.env.cellular);
            sb.append(" vpn=");
            sb.append(l6cVar.env.vpn);
            sb.append(" airplane=");
            sb.append(l6cVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(hfd hfdVar) {
        if (hfdVar == null) {
            return "null";
        }
        return "bound=" + hfdVar.bound + " primary=" + hfdVar.primary + " weak=" + hfdVar.weak + " required=" + hfdVar.required + " restricted=" + hfdVar.restricted + " limited=" + hfdVar.limited + " until=" + hfdVar.until_date + " prompt=" + hfdVar.prompt + " next_check=" + hfdVar.next_check + " last_seq=" + hfdVar.last_seq;
    }

    public static hoa n(int i) {
        hoa hoaVar;
        hoa[] hoaVarArr = a0;
        hoa hoaVar2 = hoaVarArr[i];
        if (hoaVar2 != null) {
            return hoaVar2;
        }
        synchronized (hoa.class) {
            hoaVar = hoaVarArr[i];
            if (hoaVar == null) {
                hoaVar = new hoa(i);
                hoaVarArr[i] = hoaVar;
            }
        }
        return hoaVar;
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
        if (w4.o(context)) {
            try {
                re.w(context, new gt((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    goa goaVar = new goa();
                    goaVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), goaVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(goaVar);
                    }
                }
            } catch (Throwable th2) {
                qe4.g(th2, true);
            }
        }
    }

    public final void A(d7d d7dVar) {
        if (d7dVar.state == null) {
            return;
        }
        Utilities.d.b(new s2a((Object) this, (Object) d7dVar, (byte) 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B() {
        int i;
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.prompt != null && !this.a && getMessagesController().r4.C.f) {
            awc awcVar = hfdVar.prompt;
            if (awcVar == awc.b) {
                if (!v4.j(a.b)) {
                    i = 0;
                    if (w4.q(a.b).b == 1) {
                        int f = getMessagesController().r4.F.f();
                        if ((this.M && i == 1) || getConnectionsManager().getCurrentTime() - z().getInt("simb_prompted", 0) >= f) {
                            return i;
                        }
                    }
                }
            } else if (awcVar == awc.a && !s()) {
                i = 1;
                if (w4.q(a.b).b == 1) {
                }
            }
        }
        return -1;
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        hfd hfdVar = this.c;
        if (hfdVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(hfdVar.getObjectSize());
            hfdVar.serializeToStream(serializedData);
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
                ((l6c) obj).serializeToStream(serializedData2);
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
        this.J = new pv6((Object) this, (Object) str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            pm.h3(new coa(this, (byte) 4));
            if (z) {
                return;
            }
            v("unfrozen");
            pm.h3(new coa(this, (byte) 3));
        }
    }

    public final String a() {
        s8d f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(g8d g8dVar, String str) {
        ArrayList z0 = gg7.z0(g8dVar, d7d.class);
        if (!z0.isEmpty()) {
            c(((d7d) c50.g(1, z0)).state, str);
        }
        getMessagesController().d4(g8dVar, false);
    }

    public final void c(hfd hfdVar, String str) {
        awc awcVar;
        int i;
        awc awcVar2 = awc.c;
        StringBuilder p = qp8.p("state from ", str, ": ");
        p.append(g(hfdVar));
        v(p.toString());
        hfd hfdVar2 = this.c;
        this.c = hfdVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        byte b = 0;
        if (hfdVar.bound && hfdVar.primary) {
            pm.h3(new doa(b));
        }
        if ((hfdVar2 != null && hfdVar2.primary && !hfdVar.primary) || !hfdVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (hfdVar.bound && hfdVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        pm.h3(new coa(this, (byte) 4));
        if (hfdVar.restricted != this.a) {
            F(hfdVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (awcVar = hfdVar.prompt) != awc.a && awcVar != awc.b) {
            h("recovery", this.V ? "cleared_tap" : "cleared_auto", this.U);
            this.U = null;
            D();
        }
        boolean z = hfdVar2 != null && hfdVar2.prompt == awcVar2;
        if (hfdVar.prompt == awcVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        if (r()) {
            boolean z2 = "recovery".equals(str) || "permission_result".equals(str);
            if (z2 || e()) {
                t41 m = v4.m(this.d, a.b, a());
                if (m.b) {
                    v("check (" + str + "): transitional SIM state");
                    int i = this.I;
                    this.I = i + 1;
                    if (i < 6) {
                        E(10000L, str, z);
                        return 0L;
                    }
                } else {
                    this.I = 0;
                    String C = C((l6c) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        l6c l6cVar = (l6c) m.c;
                        l6cVar.trigger = str;
                        l6cVar.seq = w();
                        l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        l6cVar.fresh = true;
                        this.n = C;
                        StringBuilder p = qp8.p("check (", str, "): ");
                        p.append(f(l6cVar));
                        v(p.toString());
                        k(l6cVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return l6cVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        hfd hfdVar = this.c;
        if (getMessagesController().r4.C.f) {
            return true;
        }
        return hfdVar != null && hfdVar.required;
    }

    public final void h(String str, String str2, String str3) {
        joa joaVar = this.R;
        if (joaVar.f()) {
            g6c j = j(str);
            j.ui_event = str2;
            j.correlation_id = str3;
            joaVar.a(j);
        }
    }

    public final void i(String str, String str2) {
        if (this.R.f()) {
            g6c j = j("bind");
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

    public final g6c j(String str) {
        String str2;
        int i;
        String str3;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        g6c g6cVar = new g6c();
        g6cVar.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        g6cVar.trigger = str;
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
        g6cVar.network = str2;
        g6cVar.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        x38 q = w4.q(context);
        int[] iArr = new int[1];
        g6cVar.subscriptions = w4.r(context, iArr);
        g6cVar.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        g6cVar.active_subscription_count = iArr[0];
        g6cVar.flags |= 10;
        hfd hfdVar = this.c;
        if (hfdVar != null && hfdVar.bound && hfdVar.primary) {
            byte b = q.b;
            if (b != 1) {
                if (b == 2) {
                    str4 = "no_subscription";
                }
            } else if (((int[]) q.c).length != 0) {
                int i2 = this.d;
                str4 = i2 <= 0 ? "bound_missing" : q.b(i2) ? "bound_ready" : "different_subscription";
            } else if (Build.VERSION.SDK_INT < 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
                str4 = "permission_missing";
            }
            g6cVar.reason = str4;
            int i3 = this.d;
            g6cVar.sim_changed = i3 > 0 && ((int[]) q.c).length > 0 && !q.b(i3);
        }
        byte b2 = q.b;
        g6cVar.sim_present = b2 == 1;
        if (b2 == 1) {
            j6c j6cVar = new j6c();
            int i4 = this.d;
            int i5 = (i4 <= 0 || !q.b(i4)) ? -1 : this.d;
            if (i5 < 0) {
                int[] iArr2 = (int[]) q.c;
                if (iArr2.length == 1) {
                    i5 = iArr2[0];
                }
            }
            if (i5 > 0) {
                j6cVar.subscription_id = i5;
                j6cVar.flags |= 1;
            } else if (((int[]) q.c).length > 1) {
                j6cVar.ambiguous = true;
            }
            if (i5 > 0) {
                int i6 = 0;
                while (true) {
                    int[] iArr3 = (int[]) q.c;
                    if (i6 >= iArr3.length) {
                        str3 = null;
                        break;
                    }
                    if (iArr3[i6] == i5) {
                        str3 = ((String[]) q.d)[i6];
                        break;
                    }
                    i6++;
                }
            } else {
                str3 = (String) q.e;
            }
            j6cVar.carrier = str3;
            g6cVar.sim = ((j6cVar.flags & 1) == 0 && !j6cVar.ambiguous && TextUtils.isEmpty(str3)) ? null : j6cVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            g6cVar.local_bound_subscription_id = i7;
            g6cVar.flags |= 64;
        }
        if (hfdVar != null && (i = this.T) > 0) {
            g6cVar.cached_state_age_seconds = Math.max(0, Math.min(31536000, g6cVar.client_date - i));
            g6cVar.flags |= 512;
        }
        g6cVar.last_server_outcome = this.S;
        return g6cVar;
    }

    public final void k(l6c l6cVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((l6c) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(l6cVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, yjf yjfVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        pm.h3(new hw1(yjfVar, i, (byte) 5));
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
        l6c l6cVar = (l6c) arrayList.get(0);
        oxd oxdVar = new oxd();
        oxdVar.status = l6cVar;
        getConnectionsManager().sendRequest(oxdVar, new boa(this, l6cVar, (byte) 0), 2);
    }

    public final boolean p() {
        hfd hfdVar = this.c;
        return (hfdVar == null || !hfdVar.limited || this.a) ? false : true;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : (Set) getMessagesController().r4.E.g) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        hfd hfdVar = this.c;
        return hfdVar != null && hfdVar.bound && hfdVar.primary;
    }

    public final boolean s() {
        hfd hfdVar = this.c;
        return (hfdVar == null || !hfdVar.bound || hfdVar.primary) ? false : true;
    }

    public final void u(coa coaVar) {
        Utilities.d.b(new s2a((Object) this, (Object) coaVar, (byte) 25));
    }

    public final void v(String str) {
        if (n21.a) {
            qe4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        currentTimeMillis = j > 0 ? j + 1 : System.currentTimeMillis();
        hfd hfdVar = this.c;
        if (hfdVar != null) {
            long j2 = hfdVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new coa(this, (byte) 11));
    }

    public final void y() {
        if (p() || B() >= 0) {
            pm.h3(new coa(this, (byte) 5));
        }
    }

    public final SharedPreferences z() {
        return gg7.w1(this.currentAccount).d4;
    }
}
