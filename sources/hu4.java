// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class hu4 extends w03 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ iu4 c;
    public Object d;
    public eu4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu4(iu4 iu4Var, v03 v03Var) {
        super(v03Var);
        this.c = iu4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.d(null, this);
    }
}
