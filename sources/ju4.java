// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ju4 extends w03 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ bb4 c;
    public bb4 d;
    public eu4 e;
    public s8a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju4(bb4 bb4Var, v03 v03Var) {
        super(v03Var);
        this.c = bb4Var;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.d(null, this);
    }
}
