// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp2 implements vkc, xk7 {
    public final /* synthetic */ pp2 a;

    @Override // xk7
    public final void a(String str) {
        pp2 pp2Var = this.a;
        pp2Var.getMessagesController().M0(Long.valueOf(-pp2Var.b));
        pp2Var.showDialog(new jp2(pp2Var.getParentActivity(), null, pp2Var.b, new tx1(pp2Var, str, (byte) 10)));
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((ggc) obj);
    }
}
