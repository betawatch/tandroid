// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs2 implements iyc, ct7 {
    public final /* synthetic */ js2 a;

    @Override // ct7
    public final void a(String str) {
        js2 js2Var = this.a;
        js2Var.getMessagesController().N0(Long.valueOf(-js2Var.b));
        js2Var.showDialog(new cs2(js2Var.getParentActivity(), null, js2Var.b, new ww1(js2Var, str, (byte) 11)));
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((htc) obj);
    }
}
