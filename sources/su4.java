// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class su4 extends w03 {
    public ou4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ ou4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(ou4 ou4Var, v03 v03Var) {
        super(v03Var);
        this.d = ou4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
