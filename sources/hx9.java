// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hx9 extends xy2 {
    public gea a;
    public yn7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gea d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx9(gea geaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = geaVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.D(this);
    }
}
