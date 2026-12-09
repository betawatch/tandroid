// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp2 implements elc, kl7 {
    public final /* synthetic */ qp2 a;

    @Override // kl7
    public final void a(String str) {
        qp2 qp2Var = this.a;
        qp2Var.getMessagesController().M0(Long.valueOf(-qp2Var.b));
        qp2Var.showDialog(new jp2(qp2Var.getParentActivity(), null, qp2Var.b, new xx1(qp2Var, str, (byte) 10)));
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((sgc) obj);
    }
}
