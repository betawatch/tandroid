// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i52 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ i52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = p52Var.K;
                if (!p52Var.W) {
                    p52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        p52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        p52Var.S = walletuseraddress.address;
                        p52Var.T = walletuseraddress.public_key;
                    }
                    p52Var.M.a(p52Var.S, user);
                    p52Var.w0();
                    p52Var.m0();
                    break;
                }
                break;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!p52Var.W && wallettransaction != null) {
                    p52Var.s0 = wallettransaction.fee;
                    p52Var.x0();
                    break;
                }
                break;
        }
    }
}
