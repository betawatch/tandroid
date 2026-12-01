// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class qo4 extends ey2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ro4 c;
    public Object d;
    public no4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo4(ro4 ro4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = ro4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
