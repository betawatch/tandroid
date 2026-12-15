// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ oj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.Q1 = (Long) obj;
                om3Var.r5();
                break;
            default:
                om3Var.r4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
