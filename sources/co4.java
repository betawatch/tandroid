// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class co4 extends gy2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ do4 c;
    public zn4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co4(do4 do4Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = do4Var;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
