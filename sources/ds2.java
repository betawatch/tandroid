// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds2 implements axc, os7 {
    public final /* synthetic */ hs2 a;

    @Override // os7
    public final void a(String str) {
        hs2 hs2Var = this.a;
        hs2Var.getMessagesController().O0(Long.valueOf(-hs2Var.b));
        hs2Var.showDialog(new as2(hs2Var.getParentActivity(), null, hs2Var.b, new uw1(hs2Var, str, (byte) 11)));
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((yrc) obj);
    }
}
