// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class lp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ em4 c;
    public em4 d;
    public gp4 e;
    public qx9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp4(em4 em4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = em4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
