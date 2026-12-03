// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class b6b extends yy2 {
    public c6b a;
    public hp4 b;
    public d6b c;
    public cz5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ c6b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6b(c6b c6bVar, xy2 xy2Var) {
        super(xy2Var);
        this.h = c6bVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return tz2.a;
    }
}
