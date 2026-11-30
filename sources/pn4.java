// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class pn4 extends jx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ uy6 c;
    public uy6 d;
    public kn4 e;
    public pu9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn4(uy6 uy6Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = uy6Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
