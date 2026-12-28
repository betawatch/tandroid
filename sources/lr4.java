// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class lr4 extends vy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ jf4 c;
    public jf4 d;
    public fr4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr4(jf4 jf4Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = jf4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
