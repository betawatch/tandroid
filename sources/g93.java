// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g93 extends gy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ h93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g93(h93 h93Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = h93Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
