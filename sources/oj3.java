// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ oj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // zmc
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
