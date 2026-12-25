// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class uv4 extends w13 {
    public qv4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ qv4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv4(qv4 qv4Var, v13 v13Var) {
        super(v13Var);
        this.d = qv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
