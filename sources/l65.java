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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l65 {
    public static final long[] w = {4000, 10000, 30000, 60000, 120000};
    public static final long[] x = {3000, 8000, 15000, 35000, 60000};
    public static final l65[] y = new l65[4];
    public final int a;
    public fvd b;
    public long c;
    public long d;
    public fvd f;
    public final e65 h;
    public final e65 i;
    public int j;
    public int k;
    public boolean l;
    public long n;
    public long o;
    public final e65 q;
    public final yu2 r;
    public int s;
    public h97 u;
    public int e = -1;
    public int g = -1;
    public long m = -1;
    public int p = -1;
    public int t = -1;
    public final ArrayList v = new ArrayList();

    /* JADX WARN: Type inference failed for: r1v0, types: [e65] */
    /* JADX WARN: Type inference failed for: r1v1, types: [e65] */
    /* JADX WARN: Type inference failed for: r1v2, types: [e65] */
    public l65(int i) {
        final byte b = 0;
        this.h = new Runnable(this) { // from class: e65
            public final /* synthetic */ l65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                l65 l65Var = this.b;
                switch (b2) {
                    case 0:
                        if (l65Var.g >= 0) {
                            l65Var.k(true);
                            int i2 = l65Var.g + 1;
                            l65Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(l65Var.h, l65.w[i2]);
                                break;
                            } else {
                                l65Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        l65Var.j = 0;
                        l65Var.k(true);
                        c.F(l65Var.a).O();
                        break;
                    default:
                        int i3 = l65Var.p;
                        if (i3 >= 0) {
                            l65Var.p = i3 + 1;
                            if (!l65Var.i() && l65Var.p < 5) {
                                c.F(l65Var.a).O();
                                pm.i3(l65Var.q, l65.x[l65Var.p]);
                                break;
                            } else {
                                l65Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.i = new Runnable(this) { // from class: e65
            public final /* synthetic */ l65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                l65 l65Var = this.b;
                switch (b22) {
                    case 0:
                        if (l65Var.g >= 0) {
                            l65Var.k(true);
                            int i2 = l65Var.g + 1;
                            l65Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(l65Var.h, l65.w[i2]);
                                break;
                            } else {
                                l65Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        l65Var.j = 0;
                        l65Var.k(true);
                        c.F(l65Var.a).O();
                        break;
                    default:
                        int i3 = l65Var.p;
                        if (i3 >= 0) {
                            l65Var.p = i3 + 1;
                            if (!l65Var.i() && l65Var.p < 5) {
                                c.F(l65Var.a).O();
                                pm.i3(l65Var.q, l65.x[l65Var.p]);
                                break;
                            } else {
                                l65Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.q = new Runnable(this) { // from class: e65
            public final /* synthetic */ l65 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                l65 l65Var = this.b;
                switch (b22) {
                    case 0:
                        if (l65Var.g >= 0) {
                            l65Var.k(true);
                            int i2 = l65Var.g + 1;
                            l65Var.g = i2;
                            if (i2 < 5) {
                                pm.i3(l65Var.h, l65.w[i2]);
                                break;
                            } else {
                                l65Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        l65Var.j = 0;
                        l65Var.k(true);
                        c.F(l65Var.a).O();
                        break;
                    default:
                        int i3 = l65Var.p;
                        if (i3 >= 0) {
                            l65Var.p = i3 + 1;
                            if (!l65Var.i() && l65Var.p < 5) {
                                c.F(l65Var.a).O();
                                pm.i3(l65Var.q, l65.x[l65Var.p]);
                                break;
                            } else {
                                l65Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.r = new yu2(this, b3);
        this.a = i;
        fvd fvdVar = null;
        try {
            long e = yhf.h(i).e();
            if (m(i).getLong("user_id", 0L) != e) {
                m(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = m(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.w(string));
                    fvd a = fvd.a(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    fvdVar = a;
                }
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        this.b = fvdVar;
        this.k = m(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        return i2 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static l65 e(int i) {
        l65 l65Var;
        l65[] l65VarArr = y;
        l65 l65Var2 = l65VarArr[i];
        if (l65Var2 != null) {
            return l65Var2;
        }
        synchronized (l65.class) {
            l65Var = l65VarArr[i];
            if (l65Var == null) {
                l65Var = new l65(i);
                l65VarArr[i] = l65Var;
            }
        }
        return l65Var;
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
        jq7.f(this.a).k(jq7.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.s++;
        if (this.t >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.t, true);
            this.t = -1;
        }
        h97 h97Var = this.u;
        if (h97Var != null) {
            pm.r(h97Var);
            this.u = null;
        }
    }

    public final fvd d() {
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
        fvd d = d();
        return (d != null ? Math.max(0L, d.staked) : 0L) + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        fvd d;
        if (wallettransaction != null) {
            hcd hcdVar = wallettransaction.peer;
            if ((hcdVar instanceof mcd) && ((mcd) hcdVar).action == dcd.c && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return rd7.w1(this.a).r4.H0.f && c.F(this.a).R();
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
                this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new j9e((byte) 15), new mc((byte) 0), new zu4((Object) this, (byte) 6));
            }
        }
    }

    public final void l(fvd fvdVar) {
        e65 e65Var = this.h;
        pm.r(e65Var);
        if (this.g < 0) {
            long f = f();
            this.m = f;
            fvd d = d();
            this.n = f - (d != null ? Math.max(0L, d.staked) : 0L);
            r();
        }
        this.f = fvdVar;
        this.g = 0;
        pm.i3(e65Var, w[0]);
        jq7.f(this.a).k(jq7.k4, new Object[0]);
    }

    public final void n(TLMethod tLMethod, boolean z, j65 j65Var, g65 g65Var, i65 i65Var, o3g o3gVar) {
        byte b = 0;
        int i = this.a;
        if (z) {
            if (j()) {
                o3gVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                jq7.f(i).k(jq7.k4, new Object[0]);
            }
        }
        m55 m55Var = new m55(this, o3gVar, (byte) 2);
        int i2 = 1 + this.s;
        this.s = i2;
        this.t = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc(b), new fj(this, i2, z, tLMethod, j65Var, g65Var, i65Var, o3gVar, m55Var));
    }

    public final int o() {
        int i;
        fvd d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void p(fvd fvdVar) {
        fvd fvdVar2;
        fvd fvdVar3;
        int i;
        fvd fvdVar4 = this.b;
        long j = 0;
        long j2 = fvdVar4 != null ? fvdVar4.pending_ton : 0L;
        this.b = fvdVar;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (fvdVar == null) {
            m(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(fvdVar.getObjectSize());
            fvdVar.serializeToStream(serializedData);
            m(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", yhf.h(i2).e()).apply();
            serializedData.cleanup();
            if (fvdVar.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                m(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (fvdVar != null && j2 > 0 && fvdVar.pending_ton < j2) {
            c.F(i2).O();
        }
        fvd fvdVar5 = this.b;
        e65 e65Var = this.i;
        if (fvdVar5 == null || fvdVar5.pending_ton <= 0 || (i = fvdVar5.round_closes_at) <= 0) {
            pm.r(e65Var);
            this.j = 0;
        } else if (this.j != i) {
            this.j = i;
            pm.r(e65Var);
            pm.i3(e65Var, (o() * 1000) + 30000);
        }
        if (this.g >= 0 && ((fvdVar2 = this.f) == null || fvdVar == null ? fvdVar2 != fvdVar : !(Math.abs(fvdVar2.staked - fvdVar.staked) < 10000000 && fvdVar2.pending_ton == fvdVar.pending_ton && Math.abs(fvdVar2.available - fvdVar.available) < 10000000))) {
            if (fvdVar != null && (fvdVar3 = this.f) != null) {
                j = (fvdVar3.staked - fvdVar.staked) + (fvdVar3.pending_ton - fvdVar.pending_ton);
            }
            q(j);
        }
        jq7.f(i2).k(jq7.k4, new Object[0]);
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
            jq7.f(i).a(this.r, jq7.i4);
            c.F(i).O();
            pm.i3(this.q, x[0]);
        }
        jq7.f(i).k(jq7.k4, new Object[0]);
    }

    public final void r() {
        if (this.p >= 0) {
            pm.r(this.q);
            this.p = -1;
            int i = this.a;
            jq7.f(i).n(this.r, jq7.i4);
            if (this.g < 0) {
                this.m = -1L;
                jq7.f(i).k(jq7.k4, new Object[0]);
            }
        }
    }
}
