// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class cq4 extends hz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ dq4 c;
    public dq4 d;
    public xp4 e;
    public d0a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(dq4 dq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = dq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.i(null, this);
    }
}
