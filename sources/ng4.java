// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ng4 extends ez2 {
    public og4 a;
    public Object b;
    public Object c;
    public zg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ og4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng4(og4 og4Var, ez2 ez2Var) {
        super(ez2Var);
        this.f = og4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
