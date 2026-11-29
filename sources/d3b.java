// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d3b extends gy2 {
    public e3b a;
    public qn4 b;
    public f3b c;
    public ax5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ e3b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3b(e3b e3bVar, fy2 fy2Var) {
        super(fy2Var);
        this.h = e3bVar;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.j(null, this);
        return bz2.a;
    }
}
