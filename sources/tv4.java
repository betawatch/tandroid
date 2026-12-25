// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class tv4 extends w13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ at4 c;
    public qv4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv4(at4 at4Var, v13 v13Var) {
        super(v13Var);
        this.c = at4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
