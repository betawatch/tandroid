// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr2 implements wvc, qr7 {
    public final /* synthetic */ gr2 a;

    @Override // qr7
    public final void a(String str) {
        gr2 gr2Var = this.a;
        gr2Var.getMessagesController().M0(Long.valueOf(-gr2Var.b));
        gr2Var.showDialog(new zq2(gr2Var.getParentActivity(), null, gr2Var.b, new py1(gr2Var, str, (byte) 10)));
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((zqc) obj);
    }
}
