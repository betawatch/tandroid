// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ oj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // xmc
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
