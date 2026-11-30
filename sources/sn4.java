// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class sn4 extends lx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ tn4 c;
    public Object d;
    public pn4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn4(tn4 tn4Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = tn4Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
