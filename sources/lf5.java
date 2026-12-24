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
import org.telegram.tlgen.TLMethod_wallet_getStakingInfo;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lf5 {
    public static final long[] r = {4000, 10000, 30000, 60000, 120000};
    public static final lf5[] s = new lf5[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public long d;
    public TL_wallet.walletStakingInfo f;
    public final df5 h;
    public final df5 i;
    public int j;
    public int k;
    public boolean l;
    public int n;
    public gm7 p;
    public int e = -1;
    public int g = -1;
    public long m = -1;
    public int o = -1;
    public final ArrayList q = new ArrayList();

    /* JADX WARN: Type inference failed for: r1v0, types: [df5] */
    /* JADX WARN: Type inference failed for: r1v1, types: [df5] */
    public lf5(int i) {
        final byte b = 0;
        this.h = new Runnable(this) { // from class: df5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                lf5 lf5Var = this.b;
                switch (b2) {
                    case 0:
                        if (lf5Var.g >= 0) {
                            lf5Var.j(true);
                            int i2 = lf5Var.g + 1;
                            lf5Var.g = i2;
                            if (i2 < 5) {
                                cn.h3(lf5Var.h, lf5.r[i2]);
                                break;
                            } else {
                                lf5Var.p();
                                break;
                            }
                        }
                        break;
                    default:
                        lf5Var.j = 0;
                        lf5Var.j(true);
                        c.F(lf5Var.a).O();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.i = new Runnable(this) { // from class: df5
            public final /* synthetic */ lf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                lf5 lf5Var = this.b;
                switch (b22) {
                    case 0:
                        if (lf5Var.g >= 0) {
                            lf5Var.j(true);
                            int i2 = lf5Var.g + 1;
                            lf5Var.g = i2;
                            if (i2 < 5) {
                                cn.h3(lf5Var.h, lf5.r[i2]);
                                break;
                            } else {
                                lf5Var.p();
                                break;
                            }
                        }
                        break;
                    default:
                        lf5Var.j = 0;
                        lf5Var.j(true);
                        c.F(lf5Var.a).O();
                        break;
                }
            }
        };
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            long e = hwc.h(i).e();
            if (l(i).getLong("user_id", 0L) != e) {
                l(i).edit().clear().putLong("user_id", e).apply();
            } else {
                String string = l(i).getString("info", null);
                if (!TextUtils.isEmpty(string)) {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    walletstakinginfo = TLdeserialize;
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        this.b = walletstakinginfo;
        this.k = l(this.a).getInt("no_pending_since", 0);
    }

    public static String c(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        return i2 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static lf5 e(int i) {
        lf5 lf5Var;
        lf5[] lf5VarArr = s;
        lf5 lf5Var2 = lf5VarArr[i];
        if (lf5Var2 != null) {
            return lf5Var2;
        }
        synchronized (lf5.class) {
            lf5Var = lf5VarArr[i];
            if (lf5Var == null) {
                lf5Var = new lf5(i);
                lf5VarArr[i] = lf5Var;
            }
        }
        return lf5Var;
    }

    public static SharedPreferences l(int i) {
        return a.b.getSharedPreferences("wallet_staking_" + i, 0);
    }

    public final boolean a() {
        if (this.o < 0 && this.p == null) {
            return false;
        }
        b();
        this.l = false;
        j38.f(this.a).k(j38.k4, new Object[0]);
        return true;
    }

    public final void b() {
        this.n++;
        if (this.o >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.o, true);
            this.o = -1;
        }
        gm7 gm7Var = this.p;
        if (gm7Var != null) {
            cn.r(gm7Var);
            this.p = null;
        }
    }

    public final TL_wallet.walletStakingInfo d() {
        if (h()) {
            return this.b;
        }
        return null;
    }

    public final long f() {
        if (this.g >= 0 && this.m >= 0 && h()) {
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
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && (((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionWithdrawPending) && (d = d()) != null && d.pending_ton > 0 && wallettransaction.date >= this.k) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return pq7.v1(this.a).r4.F0.f && c.F(this.a).R();
    }

    public final boolean i() {
        return this.l || this.g >= 0 || c.F(this.a).L();
    }

    public final void j(boolean z) {
        if (!h() || this.e >= 0) {
            return;
        }
        if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
            if (z || this.d <= 0 || SystemClock.elapsedRealtime() - this.d >= 15000) {
                this.e = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getStakingInfo(), new oc((byte) 0), new o35((Object) this, (byte) 6));
            }
        }
    }

    public final void k(TL_wallet.walletStakingInfo walletstakinginfo) {
        df5 df5Var = this.h;
        cn.r(df5Var);
        if (this.g < 0) {
            this.m = f();
        }
        this.f = walletstakinginfo;
        this.g = 0;
        cn.h3(df5Var, r[0]);
        j38.f(this.a).k(j38.k4, new Object[0]);
    }

    public final void m(TLMethod tLMethod, boolean z, jf5 jf5Var, hf5 hf5Var, if5 if5Var, hid hidVar) {
        int i = this.a;
        if (z) {
            if (i()) {
                hidVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.l = true;
                j38.f(i).k(j38.k4, new Object[0]);
            }
        }
        je5 je5Var = new je5(this, hidVar, (byte) 3);
        int i2 = 1 + this.n;
        this.n = i2;
        this.o = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new cg(this, i2, z, tLMethod, jf5Var, hf5Var, if5Var, hidVar, je5Var));
    }

    public final int n() {
        int i;
        TL_wallet.walletStakingInfo d = d();
        if (d == null || (i = d.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void o(TL_wallet.walletStakingInfo walletstakinginfo) {
        TL_wallet.walletStakingInfo walletstakinginfo2;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo3 = this.b;
        long j = walletstakinginfo3 != null ? walletstakinginfo3.pending_ton : 0L;
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            l(i2).edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            l(i2).edit().putString("info", Utilities.f(serializedData.toByteArray())).putLong("user_id", hwc.h(i2).e()).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.g < 0) {
                this.k = Math.max(this.k, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                l(i2).edit().putInt("no_pending_since", this.k).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.F(i2).O();
        }
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        df5 df5Var = this.i;
        if (walletstakinginfo4 == null || walletstakinginfo4.pending_ton <= 0 || (i = walletstakinginfo4.round_closes_at) <= 0) {
            cn.r(df5Var);
            this.j = 0;
        } else if (this.j != i) {
            this.j = i;
            cn.r(df5Var);
            cn.h3(df5Var, (n() * 1000) + 30000);
        }
        if (this.g >= 0 && ((walletstakinginfo2 = this.f) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            p();
        }
        j38.f(i2).k(j38.k4, new Object[0]);
    }

    public final void p() {
        cn.r(this.h);
        this.g = -1;
        this.f = null;
        this.m = -1L;
        j38.f(this.a).k(j38.k4, new Object[0]);
    }
}
