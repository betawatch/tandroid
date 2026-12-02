// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
