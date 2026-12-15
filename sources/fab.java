// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fab extends rz2 {
    public gab a;
    public kq4 b;
    public hab c;
    public r16 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ gab h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fab(gab gabVar, qz2 qz2Var) {
        super(qz2Var);
        this.h = gabVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.g(null, this);
        return m03.a;
    }
}
