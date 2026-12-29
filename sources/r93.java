// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r93 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public mi9 d;
    public pa3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ s93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r93(s93 s93Var, xy2 xy2Var) {
        super(xy2Var);
        this.h = s93Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
