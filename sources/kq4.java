// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class kq4 extends hz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ i37 c;
    public hq4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq4(i37 i37Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = i37Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.i(null, this);
    }
}
