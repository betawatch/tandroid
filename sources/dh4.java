// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dh4 extends rz2 {
    public eh4 a;
    public Object b;
    public Object c;
    public ph4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ eh4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(eh4 eh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.f = eh4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
