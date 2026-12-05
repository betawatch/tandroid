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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class i75 {
    public static final long[] l = {4000, 10000, 30000, 60000, 120000};
    public static final i75[] m = new i75[4];
    public final int a;
    public TL_wallet.walletStakingInfo b;
    public long c;
    public TL_wallet.walletStakingInfo e;
    public final a75 g;
    public final a75 h;
    public int i;
    public int j;
    public boolean k;
    public int d = -1;
    public int f = -1;

    /* JADX WARN: Type inference failed for: r0v1, types: [a75] */
    /* JADX WARN: Type inference failed for: r0v2, types: [a75] */
    public i75(int i) {
        final byte b = 0;
        this.g = new Runnable(this) { // from class: a75
            public final /* synthetic */ i75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                i75 i75Var = this.b;
                switch (b2) {
                    case 0:
                        if (i75Var.f >= 0) {
                            i75Var.g(true);
                            int i2 = i75Var.f + 1;
                            i75Var.f = i2;
                            if (i2 < 5) {
                                pl.f3(i75Var.g, i75.l[i2]);
                                break;
                            } else {
                                i75Var.m();
                                break;
                            }
                        }
                        break;
                    default:
                        i75Var.i = 0;
                        i75Var.g(true);
                        c.D(i75Var.a).M();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.h = new Runnable(this) { // from class: a75
            public final /* synthetic */ i75 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                i75 i75Var = this.b;
                switch (b22) {
                    case 0:
                        if (i75Var.f >= 0) {
                            i75Var.g(true);
                            int i2 = i75Var.f + 1;
                            i75Var.f = i2;
                            if (i2 < 5) {
                                pl.f3(i75Var.g, i75.l[i2]);
                                break;
                            } else {
                                i75Var.m();
                                break;
                            }
                        }
                        break;
                    default:
                        i75Var.i = 0;
                        i75Var.g(true);
                        c.D(i75Var.a).M();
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
            ef4.g(e, true);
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

    public static i75 c(int i) {
        i75 i75Var;
        i75[] i75VarArr = m;
        i75 i75Var2 = i75VarArr[i];
        if (i75Var2 != null) {
            return i75Var2;
        }
        synchronized (i75.class) {
            i75Var = i75VarArr[i];
            if (i75Var == null) {
                i75Var = new i75(i);
                i75VarArr[i] = i75Var;
            }
        }
        return i75Var;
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
        return kh7.s1(this.a).n4.B0.f && c.D(this.a).P();
    }

    public final boolean f() {
        return this.k || this.f >= 0 || c.D(this.a).J();
    }

    public final void g(boolean z) {
        if (!e() || this.d >= 0) {
            return;
        }
        if (z || this.b == null || SystemClock.elapsedRealtime() - this.c >= 60000) {
            this.d = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getStakingInfo(), new qc((byte) 0), new ix4((Object) this, (byte) 6));
        }
    }

    public final void h(TL_wallet.walletStakingInfo walletstakinginfo) {
        a75 a75Var = this.g;
        pl.r(a75Var);
        this.e = walletstakinginfo;
        this.f = 0;
        pl.f3(a75Var, l[0]);
        rt7.f(this.a).k(rt7.g4, new Object[0]);
    }

    public final SharedPreferences i() {
        return cq1.l(new StringBuilder("wallet_staking_"), this.a, a.b, 0);
    }

    public final void j(final TLMethod tLMethod, final boolean z, final g75 g75Var, final e75 e75Var, final f75 f75Var, final m2d m2dVar) {
        byte b = 0;
        int i = this.a;
        if (z) {
            if (f()) {
                m2dVar.a("WALLET_STAKING_BUSY");
                return;
            } else {
                this.k = true;
                rt7.f(i).k(rt7.g4, new Object[0]);
            }
        }
        final d75 d75Var = new d75(this, m2dVar, (byte) 0);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new qc(b), new yjc() { // from class: b75
            @Override // yjc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_wallet.walletStakingPrepared walletstakingprepared = (TL_wallet.walletStakingPrepared) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                i75 i75Var = i75.this;
                g75 g75Var2 = g75Var;
                e75 e75Var2 = e75Var;
                f75 f75Var2 = f75Var;
                d75 d75Var2 = d75Var;
                if (tL_error != null) {
                    str = tL_error.text;
                } else {
                    if (walletstakingprepared != null) {
                        String a = g75Var2.a(walletstakingprepared);
                        if (a != null) {
                            ef4.d("wallet staking: prepared value " + walletstakingprepared.value + " refused");
                            d75Var2.a(a);
                            return;
                        }
                        c D = c.D(i75Var.a);
                        if (D.I()) {
                            d75Var2.a("WALLET_STAKING_TRANSFER_PENDING");
                            return;
                        }
                        if (walletstakingprepared.value + 5000000 > D.A()) {
                            d75Var2.a("WALLET_STAKING_BALANCE_LOW");
                            return;
                        }
                        t65 t65Var = new t65(walletstakingprepared.destination, walletstakingprepared.value, walletstakingprepared.body, null, 3);
                        TL_wallet.WalletStakingAction run = e75Var2.run();
                        long a2 = f75Var2.a(walletstakingprepared);
                        t65Var.k = run;
                        t65Var.l = a2;
                        TL_wallet.walletStakingInfo walletstakinginfo = i75Var.b;
                        D.s0(t65Var, d75Var2, new tt(i75Var, walletstakinginfo, D, (byte) 20), new vh4(i75Var, walletstakinginfo, (byte) 19));
                        return;
                    }
                    str = "NULL_RESPONSE";
                }
                if (!z || !"WALLET_STAKING_POOL_UNREACHABLE".equals(str)) {
                    d75Var2.a(str);
                    return;
                }
                pl.f3(new nd7((Object) i75Var, (Object) tLMethod, (Object) g75Var2, (Object) e75Var2, (Object) f75Var2, (Object) m2dVar, (byte) 11), 1500L);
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
        a75 a75Var = this.h;
        if (walletstakinginfo4 == null || walletstakinginfo4.pending_ton <= 0 || (i = walletstakinginfo4.round_closes_at) <= 0) {
            pl.r(a75Var);
            this.i = 0;
        } else if (this.i != i) {
            this.i = i;
            pl.r(a75Var);
            pl.f3(a75Var, (k() * 1000) + 30000);
        }
        if (this.f >= 0 && ((walletstakinginfo2 = this.e) == null || walletstakinginfo == null ? walletstakinginfo2 != walletstakinginfo : !(Math.abs(walletstakinginfo2.staked - walletstakinginfo.staked) < 10000000 && walletstakinginfo2.pending_ton == walletstakinginfo.pending_ton && Math.abs(walletstakinginfo2.available - walletstakinginfo.available) < 10000000))) {
            m();
        }
        rt7.f(i2).k(rt7.g4, new Object[0]);
    }

    public final void m() {
        pl.r(this.g);
        this.f = -1;
        this.e = null;
        rt7.f(this.a).k(rt7.g4, new Object[0]);
    }
}
