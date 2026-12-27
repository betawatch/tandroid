// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mc3 extends p13 {
    public Object a;
    public Object b;
    public Object c;
    public ap9 d;
    public kd3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ nc3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc3(nc3 nc3Var, p13 p13Var) {
        super(p13Var);
        this.h = nc3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
