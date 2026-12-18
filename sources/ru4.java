// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ru4 extends w03 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ lu4 c;
    public ou4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru4(lu4 lu4Var, v03 v03Var) {
        super(v03Var);
        this.c = lu4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.d(null, this);
    }
}
