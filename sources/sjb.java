// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sjb extends q13 {
    public tjb a;
    public dv4 b;
    public ujb c;
    public z76 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ tjb h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjb(tjb tjbVar, p13 p13Var) {
        super(p13Var);
        this.h = tjbVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.f(null, this);
        return l23.a;
    }
}
