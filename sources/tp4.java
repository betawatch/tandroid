// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class tp4 extends yy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ up4 c;
    public qp4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp4(up4 up4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = up4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
