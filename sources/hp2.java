// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp2 implements kkc, ek7 {
    public final /* synthetic */ lp2 a;

    @Override // ek7
    public final void a(String str) {
        lp2 lp2Var = this.a;
        lp2Var.getMessagesController().M0(Long.valueOf(-lp2Var.b));
        lp2Var.showDialog(new ep2(lp2Var.getParentActivity(), null, lp2Var.b, new yy1(lp2Var, str, (byte) 9)));
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((yfc) obj);
    }
}
