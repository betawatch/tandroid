// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mv4 extends w13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ yi4 c;
    public yi4 d;
    public hv4 e;
    public g9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv4(yi4 yi4Var, v13 v13Var) {
        super(v13Var);
        this.c = yi4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
