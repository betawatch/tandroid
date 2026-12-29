// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f2 extends xy2 {
    public c2a a;
    public /* synthetic */ Object b;
    public final /* synthetic */ xa8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(xa8 xa8Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = xa8Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
