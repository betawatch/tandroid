// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class kp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ dm4 c;
    public dm4 d;
    public fp4 e;
    public px9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp4(dm4 dm4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = dm4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
