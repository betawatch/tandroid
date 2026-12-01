// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class bp4 extends ey2 {
    public wo4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ wo4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp4(wo4 wo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = wo4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
