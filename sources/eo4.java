// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class eo4 extends gy2 {
    public zn4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ zn4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo4(zn4 zn4Var, fy2 fy2Var) {
        super(fy2Var);
        this.d = zn4Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
