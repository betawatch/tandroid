// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p8b extends ez2 {
    public q8b a;
    public vp4 b;
    public r8b c;
    public t06 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ q8b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8b(q8b q8bVar, dz2 dz2Var) {
        super(dz2Var);
        this.h = q8bVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.i(null, this);
        return zz2.a;
    }
}
