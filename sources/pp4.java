// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pp4 extends xy2 {
    public qp4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qp4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(qp4 qp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = qp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
