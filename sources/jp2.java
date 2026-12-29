// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp2 implements sbf, an7 {
    public final /* synthetic */ np2 a;

    @Override // an7
    public final void a(String str) {
        np2 np2Var = this.a;
        np2Var.getMessagesController().O0(Long.valueOf(-np2Var.b));
        np2Var.showDialog(new gp2(np2Var.getParentActivity(), null, np2Var.b, new ox1(np2Var, str, (byte) 10)));
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((v6f) obj);
    }
}
