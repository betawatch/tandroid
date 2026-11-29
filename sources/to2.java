// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class to2 implements pfc, lh7 {
    public final /* synthetic */ wo2 a;

    @Override // lh7
    public final void a(String str) {
        wo2 wo2Var = this.a;
        wo2Var.getMessagesController().N0(Long.valueOf(-wo2Var.b));
        wo2Var.showDialog(new qo2(wo2Var.getParentActivity(), null, wo2Var.b, new ox1(wo2Var, str, (byte) 10)));
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((ebc) obj);
    }
}
