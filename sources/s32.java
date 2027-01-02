// default package

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w32 b;

    public /* synthetic */ s32(w32 w32Var, byte b) {
        this.a = b;
        this.b = w32Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!w32Var.c0 && wallettransaction != null) {
                    w32Var.v0 = wallettransaction.fee;
                    w32Var.y0();
                    break;
                }
                break;
            default:
                qcd qcdVar = (qcd) obj;
                String str = (String) obj2;
                w8d w8dVar = w32Var.N;
                if (!w32Var.c0) {
                    w32Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        w32Var.b0 = true;
                    }
                    if (qcdVar != null && qcdVar.user_id == w8dVar.id) {
                        w32Var.V = qcdVar.address;
                        w32Var.W = qcdVar.public_key;
                    }
                    w32Var.P.a(w8dVar, w32Var.V);
                    w32Var.x0();
                    w32Var.n0();
                    break;
                }
                break;
        }
    }
}
