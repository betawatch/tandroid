// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rc9 extends gy2 {
    public cm7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ sc9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc9(sc9 sc9Var, gy2 gy2Var) {
        super(gy2Var);
        this.c = sc9Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(this);
    }
}
