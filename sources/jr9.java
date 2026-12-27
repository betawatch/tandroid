// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jr9 extends q13 {
    public sx7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ kr9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr9(kr9 kr9Var, q13 q13Var) {
        super(q13Var);
        this.c = kr9Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(this);
    }
}
