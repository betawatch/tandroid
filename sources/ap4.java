// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ap4 extends ey2 {
    public vo4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ vo4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap4(vo4 vo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = vo4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
