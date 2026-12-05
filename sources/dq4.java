// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class dq4 extends xy2 {
    public yp4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ yp4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq4(yp4 yp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = yp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
