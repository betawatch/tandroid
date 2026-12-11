// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class g2 extends ez2 {
    public uz9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ fu8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(fu8 fu8Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = fu8Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(null, this);
    }
}
