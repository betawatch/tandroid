// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g2 extends xy2 {
    public px9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ u59 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(u59 u59Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = u59Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
