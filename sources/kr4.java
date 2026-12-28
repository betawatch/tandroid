// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes2.dex */
public final class kr4 extends vy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ dy3 c;
    public dy3 d;
    public fr4 e;
    public j0a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr4(dy3 dy3Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = dy3Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
