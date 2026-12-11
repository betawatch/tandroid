// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class jq4 extends ez2 {
    public fq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ fq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq4(fq4 fq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.d = fq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
