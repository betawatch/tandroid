// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class fv4 extends p13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ gv4 c;
    public Object d;
    public cv4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv4(gv4 gv4Var, o13 o13Var) {
        super(o13Var);
        this.c = gv4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
