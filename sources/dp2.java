// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp2 implements dkc, yj7 {
    public final /* synthetic */ hp2 a;

    @Override // yj7
    public final void a(String str) {
        hp2 hp2Var = this.a;
        hp2Var.getMessagesController().M0(Long.valueOf(-hp2Var.b));
        hp2Var.showDialog(new ap2(hp2Var.getParentActivity(), null, hp2Var.b, new ty1(hp2Var, str, (byte) 9)));
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((rfc) obj);
    }
}
