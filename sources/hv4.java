// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class hv4 extends p13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ si4 c;
    public si4 d;
    public cv4 e;
    public z8a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv4(si4 si4Var, o13 o13Var) {
        super(o13Var);
        this.c = si4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
