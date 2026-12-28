// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip2 implements b8f, vl7 {
    public final /* synthetic */ mp2 a;

    @Override // vl7
    public final void a(String str) {
        mp2 mp2Var = this.a;
        mp2Var.getMessagesController().O0(Long.valueOf(-mp2Var.b));
        mp2Var.showDialog(new fp2(mp2Var.getParentActivity(), null, mp2Var.b, new av1(mp2Var, str, (byte) 11)));
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((d3f) obj);
    }
}
