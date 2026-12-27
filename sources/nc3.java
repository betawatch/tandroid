// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nc3 extends q13 {
    public Object a;
    public Object b;
    public Object c;
    public zp9 d;
    public ld3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ oc3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc3(oc3 oc3Var, q13 q13Var) {
        super(q13Var);
        this.h = oc3Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
