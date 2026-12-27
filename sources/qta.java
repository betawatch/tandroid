// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qta extends q13 {
    public /* synthetic */ Object a;
    public final /* synthetic */ rta b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qta(rta rtaVar, q13 q13Var) {
        super(q13Var);
        this.b = rtaVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.b(this);
    }
}
