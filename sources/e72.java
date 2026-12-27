// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e72 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l72 b;

    public /* synthetic */ e72(l72 l72Var, byte b) {
        this.a = b;
        this.b = l72Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        l72 l72Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = l72Var.N;
                if (!l72Var.c0) {
                    l72Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        l72Var.b0 = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        l72Var.V = walletuseraddress.address;
                        l72Var.W = walletuseraddress.public_key;
                    }
                    l72Var.P.a(l72Var.V, user);
                    l72Var.x0();
                    l72Var.n0();
                    break;
                }
                break;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!l72Var.c0 && wallettransaction != null) {
                    l72Var.v0 = wallettransaction.fee;
                    l72Var.y0();
                    break;
                }
                break;
        }
    }
}
