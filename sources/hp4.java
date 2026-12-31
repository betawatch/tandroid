// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class hp4 extends ix2 {
    public dp4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ dp4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp4(dp4 dp4Var, hx2 hx2Var) {
        super(hx2Var);
        this.d = dp4Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
