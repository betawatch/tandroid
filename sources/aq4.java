// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class aq4 extends ez2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ bq4 c;
    public bq4 d;
    public vp4 e;
    public uz9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(bq4 bq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = bq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.i(null, this);
    }
}
