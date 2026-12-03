// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class lp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ m17 c;
    public m17 d;
    public fp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp4(m17 m17Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = m17Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
