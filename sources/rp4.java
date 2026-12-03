// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class rp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ sp4 c;
    public op4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(sp4 sp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = sp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
