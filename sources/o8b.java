// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o8b extends vy2 {
    public p8b a;
    public fr4 b;
    public q8b c;
    public h26 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ p8b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8b(p8b p8bVar, uy2 uy2Var) {
        super(uy2Var);
        this.h = p8bVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.f(null, this);
        return qz2.a;
    }
}
