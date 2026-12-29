// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mr4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ kf4 c;
    public kf4 d;
    public gr4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr4(kf4 kf4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = kf4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
