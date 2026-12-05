// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class bq4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ cq4 c;
    public yp4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq4(cq4 cq4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = cq4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
