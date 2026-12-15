// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ch4 extends rz2 {
    public eh4 a;
    public lg4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ eh4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch4(eh4 eh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = eh4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
