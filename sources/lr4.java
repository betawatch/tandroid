// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes2.dex */
public final class lr4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ey3 c;
    public ey3 d;
    public gr4 e;
    public c2a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr4(ey3 ey3Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = ey3Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
