// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class tr4 extends xy2 {
    public pr4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ pr4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr4(pr4 pr4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = pr4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
