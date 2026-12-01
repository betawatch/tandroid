// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po2 implements qhc, ti7 {
    public final /* synthetic */ to2 a;

    @Override // ti7
    public final void a(String str) {
        to2 to2Var = this.a;
        to2Var.getMessagesController().M0(Long.valueOf(-to2Var.b));
        to2Var.showDialog(new mo2(to2Var.getParentActivity(), null, to2Var.b, new gy1(to2Var, str, (byte) 9)));
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.a0((fdc) obj);
    }
}
