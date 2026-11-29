// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a52 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i52 b;

    public /* synthetic */ a52(i52 i52Var, byte b) {
        this.a = b;
        this.b = i52Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = i52Var.r;
                if (!i52Var.L) {
                    i52Var.J = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        i52Var.K = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        i52Var.H = walletuseraddress.address;
                        i52Var.I = walletuseraddress.public_key;
                    }
                    i52Var.w.a(i52Var.H, user);
                    i52Var.i0();
                    i52Var.Y();
                    break;
                }
                break;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!i52Var.L && wallettransaction != null) {
                    i52Var.h0 = wallettransaction.fee;
                    i52Var.j0();
                    break;
                }
                break;
        }
    }
}
