// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mp4 extends xy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ n17 c;
    public n17 d;
    public gp4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp4(n17 n17Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = n17Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
