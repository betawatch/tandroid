// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class h85 {
    public static final long[] w = {4000, 10000, 30000, 60000, 120000};
    public static final long[] x = {3000, 8000, 15000, 35000, 60000};
    public static final h85[] y = new h85[4];
    public final int a;
    public avd b;
    public long c;
    public long d;
    public avd f;
    public final a85 h;
    public final a85 i;
    public int j;
    public int k;
    public boolean l;
    public long n;
    public long o;
    public final a85 q;
    public final wv2 r;
    public int s;
    public vb7 u;
    public int e = -1;
    public int g = -1;
    public long m = -1;
    public int p = -1;
    public int t = -1;
    public final ArrayList v = new ArrayList();

    /* JADX WARN: Type inference failed for: r1v0, types: [a85] */
    /* JADX WARN: Type inference failed for: r1v1, types: [a85] */
    /* JADX WARN: Type inference failed for: r1v2, types: [a85] */
    public h85(int i) {
        final byte b = 0;
        this.h = new Runnable(this) { // from class: a85
            public final /* synthetic */ h85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                h85 h85Var = this.b;
                switch (b2) {
                    case 0:
                        if (h85Var.g >= 0) {
                            h85Var.k(true);
                            int i2 = h85Var.g + 1;
                            h85Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(h85Var.h, h85.w[i2]);
                                break;
                            } else {
                                h85Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        h85Var.j = 0;
                        h85Var.k(true);
                        c.F(h85Var.a).O();
                        break;
                    default:
                        int i3 = h85Var.p;
                        if (i3 >= 0) {
                            h85Var.p = i3 + 1;
                            if (!h85Var.i() && h85Var.p < 5) {
                                c.F(h85Var.a).O();
                                pm.i3(h85Var.q, h85.x[h85Var.p]);
                                break;
                            } else {
                                h85Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.i = new Runnable(this) { // from class: a85
            public final /* synthetic */ h85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                h85 h85Var = this.b;
                switch (b22) {
                    case 0:
                        if (h85Var.g >= 0) {
                            h85Var.k(true);
                            int i2 = h85Var.g + 1;
                            h85Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(h85Var.h, h85.w[i2]);
                                break;
                            } else {
                                h85Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        h85Var.j = 0;
                        h85Var.k(true);
                        c.F(h85Var.a).O();
                        break;
                    default:
                        int i3 = h85Var.p;
                        if (i3 >= 0) {
                            h85Var.p = i3 + 1;
                            if (!h85Var.i() && h85Var.p < 5) {
                                c.F(h85Var.a).O();
                                pm.i3(h85Var.q, h85.x[h85Var.p]);
                                break;
                            } else {
                                h85Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.q = new Runnable(this) { // from class: a85
            public final /* synthetic */ h85 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                h85 h85Var = this.b;
                switch (b22) {
                    case 0:
                        if (h85Var.g >= 0) {
                            h85Var.k(true);
                            int i2 = h85Var.g + 1;
                            h85Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(h85Var.h, h85.w[i2]);
                                break;
                            } else {
                                h85Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        h85Var.j = 0;
                        h85Var.k(true);
                        c.F(h85Var.a).O();
                        break;
                    default:
                        int i3 = h85Var.p;
                        if (i3 >= 0) {
                            h85Var.p = i3 + 1;
                            if (!h85Var.i() && h85Var.p < 5) {
                                c.F(h85Var.a).O();
                                pm.i3(h85Var.q, h85.x[h85Var.p]);
                                break;
                            } else {
                                h85Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.r = new wv2(this, b3);
        this.a = i;
        avd avdVar = null;
        try {
            long e = zhf.h(i).e();
            if (m(i).getLong("user_id", 0L) != e) {
                m(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = m(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    avd a = avd.a(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    avdVar = a;
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        this.b = avdVar;
        this.k = m(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        return i2 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static h85 e(int i) {
        h85 h85Var;
        h85[] h85VarArr = y;
        h85 h85Var2 = h85VarArr[i];
        if (h85Var2 != null) {
            return h85Var2;
        }
        synchronized (h85.class) {
            h85Var = h85VarArr[i];
            if (h85Var == null) {
                h85Var = new h85(i);
                h85VarArr[i] = h85Var;
            }
        }
        return h85Var;
    }

    public static SharedPreferences m(int i) {
        return a.b.getSharedPreferences("wallet_staking_" + i, 0);
    }

    public final boolean a() {
        if (this.t < 0 && this.u == null) {
            return false;
        }
        b();
        this.l = false;
        ws7.f(this.a).k(ws7.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.s++;
        if (this.t >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.t, true);
            this.t = -1;
        }
        vb7 vb7Var = this.u;
        if (vb7Var != null) {
            pm.r(vb7Var);
            this.u = null;
        }
    }

    public final avd d() {
        if (h()) {
            return this.b;
        }
        return null;
    }

    public final long f() {
        if ((this.g >= 0 || this.p >= 0) && this.m >= 0 && h()) {
            return this.m;
        }
        long C = c.F(this.a).C();
        avd d = d();
        return (d != null ? Math.max(0L, d.staked) : 0L) + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        avd d;
        if (wallettransaction != null) {
            dcd dcdVar = wallettransaction.peer;
            if ((dcdVar instanceof icd) && ((icd) dcdVar).action == zbd.c && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return gg7.w1(this.a).r4.H0.f && c.F(this.a).R();
    }

    public final boolean i() {
        return Math.abs((c.F(this.a).C() - this.n) - this.o) <= 100000000;
    }

    public final boolean j() {
        return this.l || this.g >= 0 || c.F(this.a).L();
    }

    public final void k(boolean z) {
        if (!h() || this.e >= 0) {
            return;
        }
        if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
            if (z || this.d <= 0 || SystemClock.elapsedRealtime() - this.d >= 15000) {
                this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new e9e((byte) 15), new mc((byte) 0), new tw4((Object) this, (byte) 6));
            }
        }
    }

    public final void l(avd avdVar) {
        a85 a85Var = this.h;
        pm.r(a85Var);
        if (this.g < 0) {
            long f = f();
            this.m = f;
            avd d = d();
            this.n = f - (d != null ? Math.max(0L, d.staked) : 0L);
            r();
        }
        this.f = avdVar;
        this.g = 0;
        pm.i3(a85Var, w[0]);
        ws7.f(this.a).k(ws7.k4, new Object[0]);
    }

    public final void n(TLMethod tLMethod, boolean z, f85 f85Var, c85 c85Var, e85 e85Var, r3g r3gVar) {
        byte b = 0;
        int i = this.a;
        if (z) {
            if (j()) {
                r3gVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                ws7.f(i).k(ws7.k4, new Object[0]);
            }
        }
        i75 i75Var = new i75(this, r3gVar, (byte) 2);
        int i2 = 1 + this.s;
        this.s = i2;
        this.t = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc(b), new gj(this, i2, z, tLMethod, f85Var, c85Var, e85Var, r3gVar, i75Var));
    }

    public final int o() {
        int i;
        avd d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void p(avd avdVar) {
        avd avdVar2;
        avd avdVar3;
        int i;
        avd avdVar4 = this.b;
        long j = 0;
        long j2 = avdVar4 != null ? avdVar4.pending_ton : 0L;
        this.b = avdVar;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (avdVar == null) {
            m(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(avdVar.getObjectSize());
            avdVar.serializeToStream(serializedData);
            m(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", zhf.h(i2).e()).apply();
            serializedData.cleanup();
            if (avdVar.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                m(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (avdVar != null && j2 > 0 && avdVar.pending_ton < j2) {
            c.F(i2).O();
        }
        avd avdVar5 = this.b;
        a85 a85Var = this.i;
        if (avdVar5 == null || avdVar5.pending_ton <= 0 || (i = avdVar5.round_closes_at) <= 0) {
            pm.r(a85Var);
            this.j = 0;
        } else if (this.j != i) {
            this.j = i;
            pm.r(a85Var);
            pm.i3(a85Var, (o() * 1000) + 30000);
        }
        if (this.g >= 0 && ((avdVar2 = this.f) == null || avdVar == null ? avdVar2 != avdVar : !(Math.abs(avdVar2.staked - avdVar.staked) < 10000000 && avdVar2.pending_ton == avdVar.pending_ton && Math.abs(avdVar2.available - avdVar.available) < 10000000))) {
            if (avdVar != null && (avdVar3 = this.f) != null) {
                j = (avdVar3.staked - avdVar.staked) + (avdVar3.pending_ton - avdVar.pending_ton);
            }
            q(j);
        }
        ws7.f(i2).k(ws7.k4, new Object[0]);
    }

    public final void q(long j) {
        pm.r(this.h);
        this.g = -1;
        this.f = null;
        this.o = j;
        long j2 = this.m;
        int i = this.a;
        if (j2 < 0 || Math.abs(j) <= 100000000 || i()) {
            this.m = -1L;
        } else {
            this.p = 0;
            ws7.f(i).a(this.r, ws7.i4);
            c.F(i).O();
            pm.i3(this.q, x[0]);
        }
        ws7.f(i).k(ws7.k4, new Object[0]);
    }

    public final void r() {
        if (this.p >= 0) {
            pm.r(this.q);
            this.p = -1;
            int i = this.a;
            ws7.f(i).n(this.r, ws7.i4);
            if (this.g < 0) {
                this.m = -1L;
                ws7.f(i).k(ws7.k4, new Object[0]);
            }
        }
    }
}
