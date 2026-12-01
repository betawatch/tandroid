// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ro4 extends ey2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ jl4 c;
    public jl4 d;
    public mo4 e;
    public ax9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro4(jl4 jl4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = jl4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
