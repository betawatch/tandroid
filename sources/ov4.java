// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class ov4 extends y13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ aj4 c;
    public aj4 d;
    public jv4 e;
    public gaa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov4(aj4 aj4Var, x13 x13Var) {
        super(x13Var);
        this.c = aj4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
