// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i5b extends ey2 {
    public j5b a;
    public mo4 b;
    public k5b c;
    public gy5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ j5b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5b(j5b j5bVar, dy2 dy2Var) {
        super(dy2Var);
        this.h = j5bVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.k(null, this);
        return zy2.a;
    }
}
