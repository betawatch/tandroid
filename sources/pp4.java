// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pp4 extends yy2 {
    public qp4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ qp4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(qp4 qp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = qp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
