// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class na3 extends ez2 {
    public va3 a;
    public o8b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ va3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na3(va3 va3Var, dz2 dz2Var) {
        super(dz2Var);
        this.e = va3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
