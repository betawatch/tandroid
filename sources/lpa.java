// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lpa extends xy2 {
    public String a;
    public jpa b;
    public /* synthetic */ Object c;
    public final /* synthetic */ mpa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpa(mpa mpaVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = mpaVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
