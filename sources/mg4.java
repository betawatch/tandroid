// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mg4 extends ez2 {
    public og4 a;
    public vf4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ og4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg4(og4 og4Var, ez2 ez2Var) {
        super(ez2Var);
        this.e = og4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
