// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r52 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y52 b;

    public /* synthetic */ r52(y52 y52Var, byte b) {
        this.a = b;
        this.b = y52Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y52 y52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = y52Var.K;
                if (!y52Var.W) {
                    y52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        y52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        y52Var.S = walletuseraddress.address;
                        y52Var.T = walletuseraddress.public_key;
                    }
                    y52Var.M.a(y52Var.S, user);
                    y52Var.w0();
                    y52Var.m0();
                    break;
                }
                break;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!y52Var.W && wallettransaction != null) {
                    y52Var.s0 = wallettransaction.fee;
                    y52Var.x0();
                    break;
                }
                break;
        }
    }
}
