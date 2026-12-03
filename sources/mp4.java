// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mp4 extends yy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ em4 c;
    public em4 d;
    public hp4 e;
    public qx9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp4(em4 em4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = em4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
