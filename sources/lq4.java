// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class lq4 extends hz2 {
    public hq4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ hq4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq4(hq4 hq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.d = hq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
