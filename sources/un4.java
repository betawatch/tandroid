// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class un4 extends lx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ vz6 c;
    public vz6 d;
    public pn4 e;
    public xv9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un4(vz6 vz6Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = vz6Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
