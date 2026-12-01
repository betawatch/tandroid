// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class h5b extends ey2 {
    public i5b a;
    public no4 b;
    public j5b c;
    public hy5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ i5b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5b(i5b i5bVar, dy2 dy2Var) {
        super(dy2Var);
        this.h = i5bVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return zy2.a;
    }
}
