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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eta extends ph0 {
    public static final eta[] a0 = new eta[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public dy6 J;
    public long K;
    public d8f L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final gta R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public zsa W;
    public String X;
    public q7c Y;
    public s7c Z;
    public volatile boolean a;
    public boolean b;
    public volatile l4d c;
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
    public eta(int i) {
        super(i);
        SerializedData serializedData;
        l4d l4dVar;
        l4d l4dVar2;
        String string;
        SerializedData serializedData2;
        s7c s7cVar;
        this.d = -1;
        this.f = new ArrayList();
        this.O = -1;
        this.Q = -1;
        this.R = new gta(i);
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
                        int i2 = l4d.a;
                        l4dVar = null;
                    } else {
                        l4dVar = new l4d();
                    }
                    l4dVar2 = (l4d) TLObject.TLdeserialize("account.simBindState", l4dVar, (InputSerializedData) serializedData, readInt32, true);
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        tg4.g(th, true);
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                        l4dVar2 = null;
                        this.c = l4dVar2;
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
            this.c = l4dVar2;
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
                            int i4 = s7c.a;
                            s7cVar = null;
                        } else {
                            s7cVar = new s7c();
                        }
                        arrayList.add((s7c) TLObject.TLdeserialize("inputSimStatus", s7cVar, (InputSerializedData) serializedData2, readInt323, true));
                    }
                    serializedData2.cleanup();
                } catch (Throwable th4) {
                    th = th4;
                    serializedData3 = serializedData2;
                    try {
                        tg4.g(th, true);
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
        l4dVar2 = null;
        this.c = l4dVar2;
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

    public static String C(s7c s7cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(s7cVar.status);
        sb.append(':');
        sb.append(s7cVar.matched_subscription_id);
        sb.append(':');
        sb.append(s7cVar.ambiguous);
        sb.append(':');
        sb.append(s7cVar.active_subscription_count);
        ArrayList<r7c> arrayList = s7cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                r7c r7cVar = arrayList.get(i);
                i++;
                r7c r7cVar2 = r7cVar;
                sb.append('/');
                sb.append(r7cVar2.slot_index);
                sb.append(',');
                sb.append(r7cVar2.subscription_id);
                sb.append(',');
                sb.append(r7cVar2.number_readable);
                sb.append(',');
                sb.append(r7cVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(s7c s7cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(s7cVar.status);
        sb.append(" seq=");
        sb.append(s7cVar.seq);
        sb.append(" matched=");
        sb.append(s7cVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(s7cVar.ambiguous);
        sb.append(" count=");
        sb.append(s7cVar.active_subscription_count);
        ArrayList<r7c> arrayList = s7cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                r7c r7cVar = arrayList.get(i);
                i++;
                r7c r7cVar2 = r7cVar;
                sb.append(" [slot ");
                sb.append(r7cVar2.slot_index);
                sb.append(" sub=");
                sb.append(r7cVar2.subscription_id);
                sb.append(" readable=");
                sb.append(r7cVar2.number_readable);
                sb.append(" matches=");
                sb.append(r7cVar2.number_matches);
                sb.append(" mcc=");
                sb.append(r7cVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (s7cVar.env != null) {
            sb.append(" env wifi=");
            sb.append(s7cVar.env.wifi);
            sb.append(" cell=");
            sb.append(s7cVar.env.cellular);
            sb.append(" vpn=");
            sb.append(s7cVar.env.vpn);
            sb.append(" airplane=");
            sb.append(s7cVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(l4d l4dVar) {
        if (l4dVar == null) {
            return "null";
        }
        return "bound=" + l4dVar.bound + " primary=" + l4dVar.primary + " weak=" + l4dVar.weak + " required=" + l4dVar.required + " restricted=" + l4dVar.restricted + " limited=" + l4dVar.limited + " until=" + l4dVar.until_date + " prompt=" + l4dVar.prompt + " next_check=" + l4dVar.next_check + " last_seq=" + l4dVar.last_seq;
    }

    public static eta n(int i) {
        eta etaVar;
        eta[] etaVarArr = a0;
        eta etaVar2 = etaVarArr[i];
        if (etaVar2 != null) {
            return etaVar2;
        }
        synchronized (eta.class) {
            etaVar = etaVarArr[i];
            if (etaVar == null) {
                etaVar = new eta(i);
                etaVarArr[i] = etaVar;
            }
        }
        return etaVar;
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
        if (u4.o(context)) {
            try {
                pe.w(context, new et((byte) 4), new IntentFilter("android.intent.action.SIM_STATE_CHANGED"), 4);
            } catch (Throwable th) {
                tg4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    dta dtaVar = new dta();
                    dtaVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), dtaVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(dtaVar);
                    }
                }
            } catch (Throwable th2) {
                tg4.g(th2, true);
            }
        }
    }

    public final void A(cyc cycVar) {
        if (cycVar.state == null) {
            return;
        }
        Utilities.d.b(new mda((Object) this, (Object) cycVar, (byte) 16));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B() {
        int i;
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.prompt != null && !this.a && getMessagesController().r4.B.f) {
            zoc zocVar = l4dVar.prompt;
            if (zocVar == zoc.b) {
                if (!t4.j(a.b)) {
                    i = 0;
                    if (u4.q(a.b).b == 1) {
                        int f = getMessagesController().r4.E.f();
                        if ((this.M && i == 1) || getConnectionsManager().getCurrentTime() - z().getInt("simb_prompted", 0) >= f) {
                            return i;
                        }
                    }
                }
            } else if (zocVar == zoc.a && !s()) {
                i = 1;
                if (u4.q(a.b).b == 1) {
                }
            }
        }
        return -1;
    }

    public final void D() {
        String encodeToString;
        SharedPreferences.Editor edit = z().edit();
        edit.putBoolean("simb_frozen", this.a);
        l4d l4dVar = this.c;
        if (l4dVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(l4dVar.getObjectSize());
            l4dVar.serializeToStream(serializedData);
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
                ((s7c) obj).serializeToStream(serializedData2);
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
        this.J = new dy6((Object) this, (Object) str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            nm.h3(new zsa(this, (byte) 4));
            if (z) {
                return;
            }
            v("unfrozen");
            nm.h3(new zsa(this, (byte) 3));
        }
    }

    public final String a() {
        qzc f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(ezc ezcVar, String str) {
        ArrayList z0 = gj7.z0(ezcVar, cyc.class);
        if (!z0.isEmpty()) {
            c(((cyc) h50.g(1, z0)).state, str);
        }
        getMessagesController().f4(ezcVar, false);
    }

    public final void c(l4d l4dVar, String str) {
        zoc zocVar;
        int i;
        zoc zocVar2 = zoc.c;
        StringBuilder p = vs8.p("state from ", str, ": ");
        p.append(g(l4dVar));
        v(p.toString());
        l4d l4dVar2 = this.c;
        this.c = l4dVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        if (l4dVar.bound && l4dVar.primary) {
            nm.h3(new yt6((byte) 26));
        }
        if ((l4dVar2 != null && l4dVar2.primary && !l4dVar.primary) || !l4dVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (l4dVar.bound && l4dVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        nm.h3(new zsa(this, (byte) 4));
        if (l4dVar.restricted != this.a) {
            F(l4dVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (zocVar = l4dVar.prompt) != zoc.a && zocVar != zoc.b) {
            h("recovery", this.V ? "cleared_tap" : "cleared_auto", this.U);
            this.U = null;
            D();
        }
        boolean z = l4dVar2 != null && l4dVar2.prompt == zocVar2;
        if (l4dVar.prompt == zocVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        if (r()) {
            boolean z2 = "recovery".equals(str) || "permission_result".equals(str);
            if (z2 || e()) {
                e51 m = t4.m(this.d, a.b, a());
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
                    String C = C((s7c) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        s7c s7cVar = (s7c) m.c;
                        s7cVar.trigger = str;
                        s7cVar.seq = w();
                        s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        s7cVar.fresh = true;
                        this.n = C;
                        StringBuilder p = vs8.p("check (", str, "): ");
                        p.append(f(s7cVar));
                        v(p.toString());
                        k(s7cVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return s7cVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        l4d l4dVar = this.c;
        if (getMessagesController().r4.B.f) {
            return true;
        }
        return l4dVar != null && l4dVar.required;
    }

    public final void h(String str, String str2, String str3) {
        gta gtaVar = this.R;
        if (gtaVar.f()) {
            n7c j = j(str);
            j.ui_event = str2;
            j.correlation_id = str3;
            gtaVar.a(j);
        }
    }

    public final void i(String str, String str2) {
        if (this.R.f()) {
            n7c j = j("bind");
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

    public final n7c j(String str) {
        String str2;
        int i;
        String str3;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        n7c n7cVar = new n7c();
        n7cVar.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        n7cVar.trigger = str;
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
        n7cVar.network = str2;
        n7cVar.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        p68 q = u4.q(context);
        int[] iArr = new int[1];
        n7cVar.subscriptions = u4.r(context, iArr);
        n7cVar.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        n7cVar.active_subscription_count = iArr[0];
        n7cVar.flags |= 10;
        l4d l4dVar = this.c;
        if (l4dVar != null && l4dVar.bound && l4dVar.primary) {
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
            n7cVar.reason = str4;
            int i3 = this.d;
            n7cVar.sim_changed = i3 > 0 && ((int[]) q.c).length > 0 && !q.b(i3);
        }
        byte b2 = q.b;
        n7cVar.sim_present = b2 == 1;
        if (b2 == 1) {
            q7c q7cVar = new q7c();
            int i4 = this.d;
            int i5 = (i4 <= 0 || !q.b(i4)) ? -1 : this.d;
            if (i5 < 0) {
                int[] iArr2 = (int[]) q.c;
                if (iArr2.length == 1) {
                    i5 = iArr2[0];
                }
            }
            if (i5 > 0) {
                q7cVar.subscription_id = i5;
                q7cVar.flags |= 1;
            } else if (((int[]) q.c).length > 1) {
                q7cVar.ambiguous = true;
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
            q7cVar.carrier = str3;
            n7cVar.sim = ((q7cVar.flags & 1) == 0 && !q7cVar.ambiguous && TextUtils.isEmpty(str3)) ? null : q7cVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            n7cVar.local_bound_subscription_id = i7;
            n7cVar.flags |= 64;
        }
        if (l4dVar != null && (i = this.T) > 0) {
            n7cVar.cached_state_age_seconds = Math.max(0, Math.min(31536000, n7cVar.client_date - i));
            n7cVar.flags |= 512;
        }
        n7cVar.last_server_outcome = this.S;
        return n7cVar;
    }

    public final void k(s7c s7cVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((s7c) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(s7cVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, d8f d8fVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        nm.h3(new jx1(d8fVar, i, (byte) 5));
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
        s7c s7cVar = (s7c) arrayList.get(0);
        rld rldVar = new rld();
        rldVar.status = s7cVar;
        getConnectionsManager().sendRequest(rldVar, new eh7(this, s7cVar, (byte) 29), 2);
    }

    public final boolean p() {
        l4d l4dVar = this.c;
        return (l4dVar == null || !l4dVar.limited || this.a) ? false : true;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : (Set) getMessagesController().r4.D.g) {
            if (!str2.isEmpty() && str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        l4d l4dVar = this.c;
        return l4dVar != null && l4dVar.bound && l4dVar.primary;
    }

    public final boolean s() {
        l4d l4dVar = this.c;
        return (l4dVar == null || !l4dVar.bound || l4dVar.primary) ? false : true;
    }

    public final void u(zsa zsaVar) {
        Utilities.d.b(new mda((Object) this, (Object) zsaVar, (byte) 20));
    }

    public final void v(String str) {
        if (y21.a) {
            tg4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        currentTimeMillis = j > 0 ? j + 1 : System.currentTimeMillis();
        l4d l4dVar = this.c;
        if (l4dVar != null) {
            long j2 = l4dVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new zsa(this, (byte) 11));
    }

    public final void y() {
        if (p() || B() >= 0) {
            nm.h3(new zsa(this, (byte) 5));
        }
    }

    public final SharedPreferences z() {
        return gj7.w1(this.currentAccount).d4;
    }
}
