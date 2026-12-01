// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class to4 extends ey2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ u07 c;
    public u07 d;
    public no4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to4(u07 u07Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = u07Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.k(null, this);
    }
}
