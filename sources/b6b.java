// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class b6b extends xy2 {
    public c6b a;
    public gp4 b;
    public d6b c;
    public bz5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ c6b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6b(c6b c6bVar, wy2 wy2Var) {
        super(wy2Var);
        this.h = c6bVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return sz2.a;
    }
}
