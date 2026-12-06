// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class fq4 extends cz2 {
    public bq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ bq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq4(bq4 bq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.d = bq4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
