// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ql4 extends q13 {
    public rl4 a;
    public Object b;
    public Object c;
    public cm4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ rl4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql4(rl4 rl4Var, q13 q13Var) {
        super(q13Var);
        this.f = rl4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
