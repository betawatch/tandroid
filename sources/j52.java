// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n52 b;

    public /* synthetic */ j52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!n52Var.c0 && wallettransaction != null) {
                    n52Var.v0 = wallettransaction.fee;
                    n52Var.y0();
                    break;
                }
                break;
            default:
                x4d x4dVar = (x4d) obj;
                String str = (String) obj2;
                k2d k2dVar = n52Var.N;
                if (!n52Var.c0) {
                    n52Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        n52Var.b0 = true;
                    }
                    if (x4dVar != null && x4dVar.user_id == k2dVar.id) {
                        n52Var.V = x4dVar.address;
                        n52Var.W = x4dVar.public_key;
                    }
                    n52Var.P.a(k2dVar, n52Var.V);
                    n52Var.x0();
                    n52Var.n0();
                    break;
                }
                break;
        }
    }
}
