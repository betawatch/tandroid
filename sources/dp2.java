// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp2 implements oic, nj7 {
    public final /* synthetic */ hp2 a;

    @Override // nj7
    public final void a(String str) {
        hp2 hp2Var = this.a;
        hp2Var.getMessagesController().M0(Long.valueOf(-hp2Var.b));
        hp2Var.showDialog(new ap2(hp2Var.getParentActivity(), null, hp2Var.b, new uy1(hp2Var, str, (byte) 9)));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((cec) obj);
    }
}
