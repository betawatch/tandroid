// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j42 b;

    public /* synthetic */ f42(j42 j42Var, byte b) {
        this.a = b;
        this.b = j42Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        j42 j42Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!j42Var.c0 && wallettransaction != null) {
                    j42Var.v0 = wallettransaction.fee;
                    j42Var.x0();
                    break;
                }
                break;
            default:
                mcd mcdVar = (mcd) obj;
                String str = (String) obj2;
                s8d s8dVar = j42Var.N;
                if (!j42Var.c0) {
                    j42Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        j42Var.b0 = true;
                    }
                    if (mcdVar != null && mcdVar.user_id == s8dVar.id) {
                        j42Var.V = mcdVar.address;
                        j42Var.W = mcdVar.public_key;
                    }
                    j42Var.P.a(s8dVar, j42Var.V);
                    j42Var.w0();
                    j42Var.m0();
                    break;
                }
                break;
        }
    }
}
