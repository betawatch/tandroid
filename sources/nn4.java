// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class nn4 extends jw2 {
    public jn4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ jn4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn4(jn4 jn4Var, iw2 iw2Var) {
        super(iw2Var);
        this.d = jn4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
