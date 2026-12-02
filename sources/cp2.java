// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cp2 implements oic, nj7 {
    public final /* synthetic */ gp2 a;

    @Override // nj7
    public final void a(String str) {
        gp2 gp2Var = this.a;
        gp2Var.getMessagesController().M0(Long.valueOf(-gp2Var.b));
        gp2Var.showDialog(new zo2(gp2Var.getParentActivity(), null, gp2Var.b, new ty1(gp2Var, str, (byte) 9)));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((cec) obj);
    }
}
