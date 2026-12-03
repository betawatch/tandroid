// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class a6b extends xy2 {
    public b6b a;
    public fp4 b;
    public c6b c;
    public az5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ b6b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6b(b6b b6bVar, wy2 wy2Var) {
        super(wy2Var);
        this.h = b6bVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return sz2.a;
    }
}
