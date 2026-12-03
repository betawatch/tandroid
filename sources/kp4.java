// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class kp4 extends yy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ lp4 c;
    public Object d;
    public hp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp4(lp4 lp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = lp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
