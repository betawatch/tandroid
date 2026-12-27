// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class f2 extends q13 {
    public y9a a;
    public /* synthetic */ Object b;
    public final /* synthetic */ zl8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(zl8 zl8Var, p13 p13Var) {
        super(p13Var);
        this.c = zl8Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
