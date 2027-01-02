// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class fn4 extends jw2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ nf3 c;
    public nf3 d;
    public an4 e;
    public wr9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn4(nf3 nf3Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = nf3Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.q(null, this);
    }
}
