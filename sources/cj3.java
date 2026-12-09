// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj3 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm3 b;

    public /* synthetic */ cj3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3Var.Q1 = (Long) obj;
                bm3Var.q5();
                break;
            default:
                bm3Var.q4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
