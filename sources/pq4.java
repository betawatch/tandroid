// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class pq4 extends oz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ fn4 c;
    public fn4 d;
    public kq4 e;
    public z2a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq4(fn4 fn4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = fn4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
