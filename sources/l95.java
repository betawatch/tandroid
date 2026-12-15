// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class l95 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final l95[] m = new l95[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public final d95 g;
    public final d95 h;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [d95] */
    /* JADX WARN: Type inference failed for: r0v2, types: [d95] */
    public l95(int i) {
        final byte b = 0;
        this.g = new Runnable(this) { // from class: d95
            public final /* synthetic */ l95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                l95 l95Var = this.b;
                switch (b2) {
                    case 0:
                        if (l95Var.f >= 0) {
                            l95Var.g(true);
                            int i2 = l95Var.f + 1;
                            l95Var.f = i2;
                            if (i2 < 5) {
                                bm.g3(l95Var.g, l95.l[i2]);
                                break;
                            } else {
                                l95Var.m();
                                break;
                            }
                        }
                        break;
                    default:
                        l95Var.i = 0;
                        l95Var.g(true);
                        c.D(l95Var.a).M();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.h = new Runnable(this) { // from class: d95
            public final /* synthetic */ l95 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                l95 l95Var = this.b;
                switch (b22) {
                    case 0:
                        if (l95Var.f >= 0) {
                            l95Var.g(true);
                            int i2 = l95Var.f + 1;
                            l95Var.f = i2;
                            if (i2 < 5) {
                                bm.g3(l95Var.g, l95.l[i2]);
                                break;
                            } else {
                                l95Var.m();
                                break;
                            }
                        }
                        break;
                    default:
                        l95Var.i = 0;
                        l95Var.g(true);
                        c.D(l95Var.a).M();
                        break;
                }
            }
        };
        this.a = i;
        TL_wallet.walletStakingInfo walletstakinginfo = null;
        try {
            String string = i().getString("info", null);
            if (!TextUtils.isEmpty(string)) {
                SerializedData serializedData = new SerializedData(Utilities.v(string));
                TL_wallet.walletStakingInfo TLdeserialize = TL_wallet.walletStakingInfo.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                serializedData.cleanup();
                walletstakinginfo = TLdeserialize;
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        this.b = walletstakinginfo;
        this.j = i().getInt("no_pending_since", 0);
    }

    public static String a(int i) {
        int max = Math.max(0, i);
        int i2 = max / 3600;
        int i3 = (max / 60) % 60;
        int i4 = max % 60;
        return i2 > 0 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%d:%02d", Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static l95 c(int i) {
        l95 l95Var;
        l95[] l95VarArr = m;
        l95 l95Var2 = l95VarArr[i];
        if (l95Var2 != null) {
            return l95Var2;
        }
        synchronized (l95.class) {
            l95Var = l95VarArr[i];
            if (l95Var == null) {
                l95Var = new l95(i);
                l95VarArr[i] = l95Var;
            }
        }
        return l95Var;
    }

    public final TL_wallet.walletStakingInfo b() {
        if (e()) {
            return this.b;
        }
        return null;
    }

    public final boolean d(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletStakingInfo b;
        if (wallettransaction != null) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && (((TL_wallet.walletTransactionPeerStaking) walletTransactionPeer).action instanceof TL_wallet.walletStakingActionWithdrawPending) && (b = b()) != null && b.pending_ton > 0 && wallettransaction.date >= this.j) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return lj7.s1(this.a).n4.A0.f && c.D(this.a).P();
    }

    public final boolean f() {
        return this.k || this.f >= 0 || c.D(this.a).J();
    }

    public final void g(boolean z) {
        if (!e() || this.d >= 0) {
            return;
        }
        if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
            this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new tc((byte) 0), new gy4((Object) this, (byte) 6));
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        d95 d95Var = this.g;
        bm.r(d95Var);
        this.e = walletstakinginfo;
        this.f = 0;
        bm.g3(d95Var, l[0]);
        rv7.f(this.a).k(rv7.g4, new Object[0]);
    }

    public final SharedPreferences i() {
        return ds1.o(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final j95 j95Var, final h95 h95Var, final i95 i95Var, final h5d h5dVar) {
        byte b = 0;
        int i = this.a;
        if (z) {
            if (f()) {
                h5dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                rv7.f(i).k(rv7.g4, new Object[0]);
            }
        }
        final l85 l85Var = new l85(this, h5dVar, (byte) 1);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new tc(b), new qmc() { // from class: e95
            @Override // qmc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                l95 l95Var = l95.this;
                j95 j95Var2 = j95Var;
                h95 h95Var2 = h95Var;
                i95 i95Var2 = i95Var;
                l85 l85Var2 = l85Var;
                if (tL_error != null) {
                    str = tL_error.text;
                } else {
                    if (walletstakingprepared != null) {
                        String a = j95Var2.a(walletstakingprepared);
                        if (a != null) {
                            bg4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            l85Var2.a(a);
                            return;
                        }
                        c D = c.D(l95Var.a);
                        if (D.I()) {
                            l85Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        }
                        if (walletstakingprepared.value + 5000000 > D.A()) {
                            l85Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        }
                        w85 w85Var = new w85(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                        TL_wallet.WalletStakingAction run = h95Var2.run();
                        long a2 = i95Var2.a(walletstakingprepared);
                        w85Var.k = run;
                        w85Var.l = a2;
                        TL_wallet.walletStakingInfo walletstakinginfo = l95Var.b;
                        byte b2 = 21;
                        D.t0(w85Var, l85Var2, new rd(l95Var, walletstakinginfo, D, b2), new ri4(l95Var, walletstakinginfo, b2));
                        return;
                    }
                    str = "NULL_RESPONSE";
                }
                if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    l85Var2.a(str);
                    return;
                }
                bm.g3(new zf7((Object) l95Var, (Object) tLMethod, (Object) j95Var2, (Object) h95Var2, (Object) i95Var2, (Object) h5dVar, (byte) 11), 1500L);
            }
        });
    }

    public final int k() {
        int i;
        TL_wallet.walletStakingInfo b = b();
        if (b == null || (i = b.round_closes_at) <= 0) {
            return 0;
        }
        return Math.max(0, i - ConnectionsManager.getInstance(this.a).getCurrentTime());
    }

    public final void l(TL_wallet.walletStakingInfo walletstakinginfo) {
        TL_wallet.walletStakingInfo walletstakinginfo2;
        int i;
        TL_wallet.walletStakingInfo walletstakinginfo3 = this.b;
        long j = walletstakinginfo3 != null ? walletstakinginfo3.pending_ton : 0L;
        this.b = walletstakinginfo;
        this.c = SystemClock.elapsedRealtime();
        int i2 = this.a;
        if (walletstakinginfo == null) {
            i().edit().remove("info").apply();
        } else {
            SerializedData serializedData = new SerializedData(walletstakinginfo.getObjectSize());
            walletstakinginfo.serializeToStream(serializedData);
            i().edit().putString("info", Utilities.f(serializedData.toByteArray())).apply();
            serializedData.cleanup();
            if (walletstakinginfo.pending_ton <= 0 && this.f < 0) {
                this.j = Math.max(this.j, ConnectionsManager.getInstance(i2).getCurrentTime() - 150);
                i().edit().putInt("no_pending_since", this.j).apply();
            }
        }
        if (walletstakinginfo != null && j > 0 && walletstakinginfo.pending_ton < j) {
            c.D(i2).M();
        }
        TL_wallet.walletStakingInfo walletstakinginfo4 = this.b;
        d95 d95Var = this.h;
        if (walletstakinginfo4 == null || walletstakinginfo4.pending_ton <= 0 || (i = walletstakinginfo4.round_closes_at) <= 0) {
            bm.r(d95Var);
            this.i = 0;
        } else if (this.i != i) {
            this.i = i;
            bm.r(d95Var);
            bm.g3(d95Var, (k() * 1000) + 30000);
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        rv7.f(i2).k(rv7.g4, new Object[0]);
    }

    public final void m() {
        bm.r(this.g);
        this.f = -1;
        this.e = null;
        rv7.f(this.a).k(rv7.g4, new Object[0]);
    }
}
