// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fa3 extends ez2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ga3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(ga3 ga3Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = ga3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
