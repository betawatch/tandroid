// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u52 b;

    public /* synthetic */ n52(u52 u52Var, byte b) {
        this.a = b;
        this.b = u52Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        u52 u52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = u52Var.K;
                if (!u52Var.W) {
                    u52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        u52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        u52Var.S = walletuseraddress.address;
                        u52Var.T = walletuseraddress.public_key;
                    }
                    u52Var.M.a(u52Var.S, user);
                    u52Var.w0();
                    u52Var.m0();
                    break;
                }
                break;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!u52Var.W && wallettransaction != null) {
                    u52Var.s0 = wallettransaction.fee;
                    u52Var.x0();
                    break;
                }
                break;
        }
    }
}
