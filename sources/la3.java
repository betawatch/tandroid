// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class la3 extends xy2 {
    public wd9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ na3 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = na3Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(null, false, this);
    }
}
