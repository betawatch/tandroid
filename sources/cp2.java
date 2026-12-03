// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp2 implements nic, mj7 {
    public final /* synthetic */ gp2 a;

    @Override // mj7
    public final void a(String str) {
        gp2 gp2Var = this.a;
        gp2Var.getMessagesController().M0(Long.valueOf(-gp2Var.b));
        gp2Var.showDialog(new zo2(gp2Var.getParentActivity(), null, gp2Var.b, new ty1(gp2Var, str, (byte) 9)));
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((bec) obj);
    }
}
