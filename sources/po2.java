// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class po2 implements thc, ti7 {
    public final /* synthetic */ to2 a;

    @Override // ti7
    public final void a(String str) {
        to2 to2Var = this.a;
        to2Var.getMessagesController().M0(Long.valueOf(-to2Var.b));
        to2Var.showDialog(new mo2(to2Var.getParentActivity(), null, to2Var.b, new gy1(to2Var, str, (byte) 9)));
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((hdc) obj);
    }
}
