// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class jp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ kp4 c;
    public Object d;
    public gp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp4(kp4 kp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = kp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
