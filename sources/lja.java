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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lja extends ih0 {
    public static final lja[] a0 = new lja[4];
    public static volatile long b0;
    public static boolean c0;
    public boolean H;
    public int I;
    public pq6 J;
    public long K;
    public xjf L;
    public boolean M;
    public volatile long N;
    public volatile int O;
    public volatile String P;
    public int Q;
    public final nja R;
    public String S;
    public int T;
    public String U;
    public boolean V;
    public gja W;
    public String X;
    public t4c Y;
    public v4c Z;
    public volatile boolean a;
    public boolean b;
    public volatile kfd c;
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
    public lja(int i) {
        super(i);
        SerializedData serializedData;
        kfd kfdVar;
        kfd kfdVar2;
        String string;
        SerializedData serializedData2;
        v4c v4cVar;
        this.d = -1;
        this.f = new ArrayList();
        this.O = -1;
        this.Q = -1;
        this.R = new nja(i);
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
                        int i2 = kfd.a;
                        kfdVar = null;
                    } else {
                        kfdVar = new kfd();
                    }
                    kfdVar2 = (kfd) TLObject.TLdeserialize("account.simBindState", kfdVar, (InputSerializedData) serializedData, readInt32, true);
                    serializedData.cleanup();
                } catch (Throwable th) {
                    th = th;
                    try {
                        xc4.g(th, true);
                        if (serializedData != null) {
                            serializedData.cleanup();
                        }
                        kfdVar2 = null;
                        this.c = kfdVar2;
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
            this.c = kfdVar2;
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
                            int i4 = v4c.a;
                            v4cVar = null;
                        } else {
                            v4cVar = new v4c();
                        }
                        arrayList.add((v4c) TLObject.TLdeserialize("inputSimStatus", v4cVar, (InputSerializedData) serializedData2, readInt323, true));
                    }
                    serializedData2.cleanup();
                } catch (Throwable th4) {
                    th = th4;
                    serializedData3 = serializedData2;
                    try {
                        xc4.g(th, true);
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
        kfdVar2 = null;
        this.c = kfdVar2;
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

    public static String C(v4c v4cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(v4cVar.status);
        sb.append(':');
        sb.append(v4cVar.matched_subscription_id);
        sb.append(':');
        sb.append(v4cVar.ambiguous);
        sb.append(':');
        sb.append(v4cVar.active_subscription_count);
        ArrayList<u4c> arrayList = v4cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                u4c u4cVar = arrayList.get(i);
                i++;
                u4c u4cVar2 = u4cVar;
                sb.append('/');
                sb.append(u4cVar2.slot_index);
                sb.append(',');
                sb.append(u4cVar2.subscription_id);
                sb.append(',');
                sb.append(u4cVar2.number_readable);
                sb.append(',');
                sb.append(u4cVar2.number_matches);
            }
        }
        return sb.toString();
    }

    public static String f(v4c v4cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(v4cVar.status);
        sb.append(" seq=");
        sb.append(v4cVar.seq);
        sb.append(" matched=");
        sb.append(v4cVar.matched_subscription_id);
        sb.append(" ambiguous=");
        sb.append(v4cVar.ambiguous);
        sb.append(" count=");
        sb.append(v4cVar.active_subscription_count);
        ArrayList<u4c> arrayList = v4cVar.slots;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                u4c u4cVar = arrayList.get(i);
                i++;
                u4c u4cVar2 = u4cVar;
                sb.append(" [slot ");
                sb.append(u4cVar2.slot_index);
                sb.append(" sub=");
                sb.append(u4cVar2.subscription_id);
                sb.append(" readable=");
                sb.append(u4cVar2.number_readable);
                sb.append(" matches=");
                sb.append(u4cVar2.number_matches);
                sb.append(" mcc=");
                sb.append(u4cVar2.home_mcc_mnc);
                sb.append(']');
            }
        }
        if (v4cVar.env != null) {
            sb.append(" env wifi=");
            sb.append(v4cVar.env.wifi);
            sb.append(" cell=");
            sb.append(v4cVar.env.cellular);
            sb.append(" vpn=");
            sb.append(v4cVar.env.vpn);
            sb.append(" airplane=");
            sb.append(v4cVar.env.airplane);
        }
        return sb.toString();
    }

    public static String g(kfd kfdVar) {
        if (kfdVar == null) {
            return "null";
        }
        return "bound=" + kfdVar.bound + " primary=" + kfdVar.primary + " weak=" + kfdVar.weak + " required=" + kfdVar.required + " restricted=" + kfdVar.restricted + " limited=" + kfdVar.limited + " until=" + kfdVar.until_date + " prompt=" + kfdVar.prompt + " next_check=" + kfdVar.next_check + " last_seq=" + kfdVar.last_seq;
    }

    public static lja n(int i) {
        lja ljaVar;
        lja[] ljaVarArr = a0;
        lja ljaVar2 = ljaVarArr[i];
        if (ljaVar2 != null) {
            return ljaVar2;
        }
        synchronized (lja.class) {
            ljaVar = ljaVarArr[i];
            if (ljaVar == null) {
                ljaVar = new lja(i);
                ljaVarArr[i] = ljaVar;
            }
        }
        return ljaVar;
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
                xc4.g(th, true);
            }
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    kja kjaVar = new kja();
                    kjaVar.a = true;
                    if (Build.VERSION.SDK_INT >= 30) {
                        subscriptionManager.addOnSubscriptionsChangedListener(context.getMainExecutor(), kjaVar);
                    } else {
                        subscriptionManager.addOnSubscriptionsChangedListener(kjaVar);
                    }
                }
            } catch (Throwable th2) {
                xc4.g(th2, true);
            }
        }
    }

    public final void A(h7d h7dVar) {
        if (h7dVar.state == null) {
            return;
        }
        Utilities.d.b(new iy9((Object) this, (Object) h7dVar, (byte) 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int B() {
        int i;
        kfd kfdVar = this.c;
        if (kfdVar != null && kfdVar.prompt != null && !this.a && getMessagesController().r4.C.f) {
            xvc xvcVar = kfdVar.prompt;
            if (xvcVar == xvc.b) {
                if (!v4.j(a.b)) {
                    i = 0;
                    if (w4.q(a.b).b == 1) {
                        int f = getMessagesController().r4.F.f();
                        if ((this.M && i == 1) || getConnectionsManager().getCurrentTime() - z().getInt("simb_prompted", 0) >= f) {
                            return i;
                        }
                    }
                }
            } else if (xvcVar == xvc.a && !s()) {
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
        kfd kfdVar = this.c;
        if (kfdVar == null) {
            encodeToString = null;
        } else {
            SerializedData serializedData = new SerializedData(kfdVar.getObjectSize());
            kfdVar.serializeToStream(serializedData);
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
                ((v4c) obj).serializeToStream(serializedData2);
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
        this.J = new pq6((Object) this, (Object) str, z, (byte) 26);
        Utilities.d.c(this.J, j);
    }

    public final void F(boolean z) {
        if (this.a != z) {
            this.a = z;
            ConnectionsManager.native_setSimBindFrozen(this.currentAccount, z);
            D();
            pm.h3(new gja(this, (byte) 4));
            if (z) {
                return;
            }
            v("unfrozen");
            pm.h3(new gja(this, (byte) 3));
        }
    }

    public final String a() {
        w8d f = getUserConfig().f();
        if (f != null) {
            return f.phone;
        }
        return null;
    }

    public final void b(k8d k8dVar, String str) {
        ArrayList z0 = rd7.z0(k8dVar, h7d.class);
        if (!z0.isEmpty()) {
            c(((h7d) b50.g(1, z0)).state, str);
        }
        getMessagesController().d4(k8dVar, false);
    }

    public final void c(kfd kfdVar, String str) {
        xvc xvcVar;
        int i;
        xvc xvcVar2 = xvc.c;
        StringBuilder p = qm8.p("state from ", str, ": ");
        p.append(g(kfdVar));
        v(p.toString());
        kfd kfdVar2 = this.c;
        this.c = kfdVar;
        this.T = (int) (System.currentTimeMillis() / 1000);
        byte b = 0;
        if (kfdVar.bound && kfdVar.primary) {
            pm.h3(new hja(b));
        }
        if ((kfdVar2 != null && kfdVar2.primary && !kfdVar.primary) || !kfdVar.bound) {
            this.d = -1;
            this.f.clear();
        }
        if (kfdVar.bound && kfdVar.primary && this.d <= 0 && (i = this.Q) > 0) {
            this.d = i;
        }
        this.Q = -1;
        D();
        pm.h3(new gja(this, (byte) 4));
        if (kfdVar.restricted != this.a) {
            F(kfdVar.restricted);
        }
        if (this.U != null && !this.a && !p() && (xvcVar = kfdVar.prompt) != xvc.a && xvcVar != xvc.b) {
            h("recovery", this.V ? "cleared_tap" : "cleared_auto", this.U);
            this.U = null;
            D();
        }
        boolean z = kfdVar2 != null && kfdVar2.prompt == xvcVar2;
        if (kfdVar.prompt == xvcVar2 && !z && r() && e()) {
            E(0L, "resume", false);
        }
        y();
    }

    public final long d(String str, boolean z) {
        if (r()) {
            boolean z2 = "recovery".equals(str) || "permission_result".equals(str);
            if (z2 || e()) {
                n41 m = v4.m(this.d, a.b, a());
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
                    String C = C((v4c) m.c);
                    int currentTime = getConnectionsManager().getCurrentTime();
                    if (z || !C.equals(this.n) || currentTime - this.h >= 180) {
                        v4c v4cVar = (v4c) m.c;
                        v4cVar.trigger = str;
                        v4cVar.seq = w();
                        v4cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        v4cVar.fresh = true;
                        this.n = C;
                        StringBuilder p = qm8.p("check (", str, "): ");
                        p.append(f(v4cVar));
                        v(p.toString());
                        k(v4cVar, C);
                        D();
                        if (z2) {
                            this.w = 0;
                        }
                        m();
                        return v4cVar.seq;
                    }
                }
            }
        }
        return 0L;
    }

    public final boolean e() {
        kfd kfdVar = this.c;
        if (getMessagesController().r4.C.f) {
            return true;
        }
        return kfdVar != null && kfdVar.required;
    }

    public final void h(String str, String str2, String str3) {
        nja njaVar = this.R;
        if (njaVar.f()) {
            q4c j = j(str);
            j.ui_event = str2;
            j.correlation_id = str3;
            njaVar.a(j);
        }
    }

    public final void i(String str, String str2) {
        if (this.R.f()) {
            q4c j = j("bind");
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

    public final q4c j(String str) {
        String str2;
        int i;
        String str3;
        NetworkCapabilities networkCapabilities;
        Context context = a.b;
        q4c q4cVar = new q4c();
        q4cVar.event_id = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
        q4cVar.trigger = str;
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
        q4cVar.network = str2;
        q4cVar.client_date = (int) (System.currentTimeMillis() / 1000);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        h18 q = w4.q(context);
        int[] iArr = new int[1];
        q4cVar.subscriptions = w4.r(context, iArr);
        q4cVar.check_duration_ms = (int) Math.min(3600000L, SystemClock.elapsedRealtime() - elapsedRealtime);
        q4cVar.active_subscription_count = iArr[0];
        q4cVar.flags |= 10;
        kfd kfdVar = this.c;
        if (kfdVar != null && kfdVar.bound && kfdVar.primary) {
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
            q4cVar.reason = str4;
            int i3 = this.d;
            q4cVar.sim_changed = i3 > 0 && ((int[]) q.c).length > 0 && !q.b(i3);
        }
        byte b2 = q.b;
        q4cVar.sim_present = b2 == 1;
        if (b2 == 1) {
            t4c t4cVar = new t4c();
            int i4 = this.d;
            int i5 = (i4 <= 0 || !q.b(i4)) ? -1 : this.d;
            if (i5 < 0) {
                int[] iArr2 = (int[]) q.c;
                if (iArr2.length == 1) {
                    i5 = iArr2[0];
                }
            }
            if (i5 > 0) {
                t4cVar.subscription_id = i5;
                t4cVar.flags |= 1;
            } else if (((int[]) q.c).length > 1) {
                t4cVar.ambiguous = true;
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
            t4cVar.carrier = str3;
            q4cVar.sim = ((t4cVar.flags & 1) == 0 && !t4cVar.ambiguous && TextUtils.isEmpty(str3)) ? null : t4cVar;
        }
        int i7 = this.d;
        if (i7 > 0) {
            q4cVar.local_bound_subscription_id = i7;
            q4cVar.flags |= 64;
        }
        if (kfdVar != null && (i = this.T) > 0) {
            q4cVar.cached_state_age_seconds = Math.max(0, Math.min(31536000, q4cVar.client_date - i));
            q4cVar.flags |= 512;
        }
        q4cVar.last_server_outcome = this.S;
        return q4cVar;
    }

    public final void k(v4c v4cVar, String str) {
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (str.equals(C((v4c) arrayList.get(size)))) {
                arrayList.remove(size);
            }
        }
        arrayList.add(v4cVar);
        while (arrayList.size() > 8) {
            arrayList.remove(0);
        }
    }

    public final void l(int i, xjf xjfVar) {
        this.V = false;
        if (i != 0) {
            h("recovery", "stuck", this.U);
        }
        pm.h3(new vv1(xjfVar, i, (byte) 5));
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
        v4c v4cVar = (v4c) arrayList.get(0);
        txd txdVar = new txd();
        txdVar.status = v4cVar;
        getConnectionsManager().sendRequest(txdVar, new fja(this, v4cVar, (byte) 0), 2);
    }

    public final boolean p() {
        kfd kfdVar = this.c;
        return (kfdVar == null || !kfdVar.limited || this.a) ? false : true;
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
        kfd kfdVar = this.c;
        return kfdVar != null && kfdVar.bound && kfdVar.primary;
    }

    public final boolean s() {
        kfd kfdVar = this.c;
        return (kfdVar == null || !kfdVar.bound || kfdVar.primary) ? false : true;
    }

    public final void u(gja gjaVar) {
        Utilities.d.b(new iy9((Object) this, (Object) gjaVar, (byte) 25));
    }

    public final void v(String str) {
        if (i21.a) {
            xc4.b("simbind" + this.currentAccount + ": " + str);
        }
    }

    public final synchronized long w() {
        long currentTimeMillis;
        long j = this.e;
        currentTimeMillis = j > 0 ? j + 1 : System.currentTimeMillis();
        kfd kfdVar = this.c;
        if (kfdVar != null) {
            long j2 = kfdVar.last_seq;
            if (j2 > 0 && j2 + 1 > currentTimeMillis) {
                currentTimeMillis = j2 + 1;
            }
        }
        this.e = currentTimeMillis;
        z().edit().putLong("simb_seq", this.e).commit();
        return currentTimeMillis;
    }

    public final void x() {
        Utilities.d.b(new gja(this, (byte) 11));
    }

    public final void y() {
        if (p() || B() >= 0) {
            pm.h3(new gja(this, (byte) 5));
        }
    }

    public final SharedPreferences z() {
        return rd7.w1(this.currentAccount).d4;
    }
}
