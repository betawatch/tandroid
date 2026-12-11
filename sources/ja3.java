// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ja3 extends ez2 {
    public Object a;
    public va3 b;
    public ur2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ va3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja3(va3 va3Var, ez2 ez2Var) {
        super(ez2Var);
        this.e = va3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
