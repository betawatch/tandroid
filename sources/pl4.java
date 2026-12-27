// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pl4 extends q13 {
    public rl4 a;
    public xk4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ rl4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl4(rl4 rl4Var, q13 q13Var) {
        super(q13Var);
        this.e = rl4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
