// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class qn4 extends jx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ rn4 c;
    public rn4 d;
    public kn4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn4(rn4 rn4Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = rn4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
