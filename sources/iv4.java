// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class iv4 extends q13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ti4 c;
    public ti4 d;
    public dv4 e;
    public y9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv4(ti4 ti4Var, p13 p13Var) {
        super(p13Var);
        this.c = ti4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
