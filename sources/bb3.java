// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bb3 extends rz2 {
    public jb3 a;
    public eab b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ jb3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb3(jb3 jb3Var, qz2 qz2Var) {
        super(qz2Var);
        this.e = jb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
