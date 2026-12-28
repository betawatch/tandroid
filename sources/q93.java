// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q93 extends vy2 {
    public Object a;
    public Object b;
    public Object c;
    public ug9 d;
    public oa3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ r93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(r93 r93Var, vy2 vy2Var) {
        super(vy2Var);
        this.h = r93Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
