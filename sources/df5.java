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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class df5 {
    public static final long[] w = {4000, 10000, 30000, 60000, 120000};
    public static final long[] x = {3000, 8000, 15000, 35000};
    public static final df5[] y = new df5[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public long d;
    public TL_wallet.walletStakingInfo f;
    public final we5 h;
    public final we5 i;
    public int j;
    public int k;
    public boolean l;
    public long n;
    public long o;
    public final we5 q;
    public final d03 r;
    public int s;
    public ul7 u;
    public int e = -1;
    public int g = -1;
    public long m = -1;
    public int p = -1;
    public int t = -1;
    public final ArrayList v = new ArrayList();

    /* JADX WARN: Type inference failed for: r1v0, types: [we5] */
    /* JADX WARN: Type inference failed for: r1v1, types: [we5] */
    /* JADX WARN: Type inference failed for: r1v2, types: [we5] */
    public df5(int i) {
        final byte b = 0;
        this.h = new Runnable(this) { // from class: we5
            public final /* synthetic */ df5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                df5 df5Var = this.b;
                switch (b2) {
                    case 0:
                        if (df5Var.g >= 0) {
                            df5Var.k(true);
                            int i2 = df5Var.g + 1;
                            df5Var.g = i2;
                            if (i2 < 5) {
                                an.i3(df5Var.h, df5.w[i2]);
                                break;
                            } else {
                                df5Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        df5Var.j = 0;
                        df5Var.k(true);
                        c.F(df5Var.a).O();
                        break;
                    default:
                        int i3 = df5Var.p;
                        if (i3 >= 0) {
                            df5Var.p = i3 + 1;
                            if (!df5Var.i() && df5Var.p < 4) {
                                c.F(df5Var.a).O();
                                an.i3(df5Var.q, df5.x[df5Var.p]);
                                break;
                            } else {
                                df5Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.i = new Runnable(this) { // from class: we5
            public final /* synthetic */ df5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                df5 df5Var = this.b;
                switch (b22) {
                    case 0:
                        if (df5Var.g >= 0) {
                            df5Var.k(true);
                            int i2 = df5Var.g + 1;
                            df5Var.g = i2;
                            if (i2 < 5) {
                                an.i3(df5Var.h, df5.w[i2]);
                                break;
                            } else {
                                df5Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        df5Var.j = 0;
                        df5Var.k(true);
                        c.F(df5Var.a).O();
                        break;
                    default:
                        int i3 = df5Var.p;
                        if (i3 >= 0) {
                            df5Var.p = i3 + 1;
                            if (!df5Var.i() && df5Var.p < 4) {
                                c.F(df5Var.a).O();
                                an.i3(df5Var.q, df5.x[df5Var.p]);
                                break;
                            } else {
                                df5Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.q = new Runnable(this) { // from class: we5
            public final /* synthetic */ df5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                df5 df5Var = this.b;
                switch (b22) {
                    case 0:
                        if (df5Var.g >= 0) {
                            df5Var.k(true);
                            int i2 = df5Var.g + 1;
                            df5Var.g = i2;
                            if (i2 < 5) {
                                an.i3(df5Var.h, df5.w[i2]);
                                break;
                            } else {
                                df5Var.q(0L);
                                break;
                            }
                        }
                        break;
                    case 1:
                        df5Var.j = 0;
                        df5Var.k(true);
                        c.F(df5Var.a).O();
                        break;
                    default:
                        int i3 = df5Var.p;
                        if (i3 >= 0) {
                            df5Var.p = i3 + 1;
                            if (!df5Var.i() && df5Var.p < 4) {
                                c.F(df5Var.a).O();
                                an.i3(df5Var.q, df5.x[df5Var.p]);
                                break;
                            } else {
                                df5Var.r();
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.r = new d03(this, b3);
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            long e = mfe.h(i).e();
            if (m(i).getLong("user_id", 0L) != e) {
                m(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = m(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    walletstakinginfo = TLdeserialize;
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        this.b = walletstakinginfo;
        this.k = m(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        return i2 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static df5 e(int i) {
        df5 df5Var;
        df5[] df5VarArr = y;
        df5 df5Var2 = df5VarArr[i];
        if (df5Var2 != null) {
            return df5Var2;
        }
        synchronized (df5.class) {
            df5Var = df5VarArr[i];
            if (df5Var == null) {
                df5Var = new df5(i);
                df5VarArr[i] = df5Var;
            }
        }
        return df5Var;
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
        e38.f(this.a).k(e38.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.s++;
        if (this.t >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.t, true);
            this.t = -1;
        }
        ul7 ul7Var = this.u;
        if (ul7Var != null) {
            an.r(ul7Var);
            this.u = null;
        }
    }

    public final TL_wallet.walletStakingInfo d() {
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
        TL_wallet.walletStakingInfo d = d();
        return (d != null ? Math.max(0L, d.staked) : 0L) + C;
    }

    public final boolean g(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo d;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && ((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action == pgc.c && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return kq7.w1(this.a).r4.H0.f && c.F(this.a).R();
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
                this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new ekd(), new oc((byte) 0), new j35((Object) this, (byte) 6));
            }
        }
    }

    public final void l(TL_wallet.walletStakingInfo walletstakinginfo) {
        we5 we5Var = this.h;
        an.r(we5Var);
        if (this.g < 0) {
            long f = f();
            this.m = f;
            TL_wallet.walletStakingInfo d = d();
            this.n = f - (d != null ? Math.max(0L, d.staked) : 0L);
            r();
        }
        this.f = walletstakinginfo;
        this.g = 0;
        an.i3(we5Var, w[0]);
        e38.f(this.a).k(e38.k4, new Object[0]);
    }

    public final void n(TLMethod tLMethod, boolean z, bf5 bf5Var, ye5 ye5Var, af5 af5Var, p1f p1fVar) {
        byte b = 0;
        int i = this.a;
        if (z) {
            if (j()) {
                p1fVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                e38.f(i).k(e38.k4, new Object[0]);
            }
        }
        ee5 ee5Var = new ee5(this, p1fVar, (byte) 3);
        int i2 = 1 + this.s;
        this.s = i2;
        this.t = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc(b), new bg(this, i2, z, tLMethod, bf5Var, ye5Var, af5Var, p1fVar, ee5Var));
    }

    public final int o() {
        int i;
        TL_wallet.walletStakingInfo d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void p(TL_wallet.walletStakingInfo walletstakinginfo) {
        TL_wallet.walletStakingInfo walletstakinginfo2;
        TL_wallet.walletStakingInfo walletstakinginfo3;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        long j = 0;
        long j2 = walletstakinginfo4 != null ? walletstakinginfo4.pending_ton : 0L;
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            m(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            m(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", mfe.h(i2).e()).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                m(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (walletstakinginfo != null && j2 > 0 && walletstakinginfo.pending_ton < j2) {
            c.F(i2).O();
        }
        TL_wallet.walletStakingInfo walletstakinginfo5 = this.b;
        we5 we5Var = this.i;
        if (walletstakinginfo5 == null || walletstakinginfo5.pending_ton <= 0 || (i = walletstakinginfo5.round_closes_at) <= 0) {
            an.r(we5Var);
            this.j = 0;
        } else if (this.j != i) {
            this.j = i;
            an.r(we5Var);
            an.i3(we5Var, (o() * 1000) + 30000);
        }
        if (this.g >= 0 && ((walletstakinginfo2 = this.f) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            if (walletstakinginfo != null && (walletstakinginfo3 = this.f) != null) {
                j = (walletstakinginfo3.staked - walletstakinginfo.staked) + (walletstakinginfo3.pending_ton - walletstakinginfo.pending_ton);
            }
            q(j);
        }
        e38.f(i2).k(e38.k4, new Object[0]);
    }

    public final void q(long j) {
        an.r(this.h);
        this.g = -1;
        this.f = null;
        this.o = j;
        long j2 = this.m;
        int i = this.a;
        if (j2 < 0 || Math.abs(j) <= 100000000 || i()) {
            this.m = -1L;
        } else {
            this.p = 0;
            e38.f(i).a(this.r, e38.i4);
            c.F(i).O();
            an.i3(this.q, x[0]);
        }
        e38.f(i).k(e38.k4, new Object[0]);
    }

    public final void r() {
        if (this.p >= 0) {
            an.r(this.q);
            this.p = -1;
            int i = this.a;
            e38.f(i).n(this.r, e38.i4);
            if (this.g < 0) {
                this.m = -1L;
                e38.f(i).k(e38.k4, new Object[0]);
            }
        }
    }
}
