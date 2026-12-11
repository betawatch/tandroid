// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj3 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am3 b;

    public /* synthetic */ bj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Q1 = (Long) obj;
                am3Var.r5();
                break;
            default:
                am3Var.r4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
