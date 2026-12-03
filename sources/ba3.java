// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ba3 extends xy2 {
    public Object a;
    public na3 b;
    public lr2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ na3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = na3Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
