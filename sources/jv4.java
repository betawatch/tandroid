// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class jv4 extends q13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ us4 c;
    public us4 d;
    public dv4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv4(us4 us4Var, p13 p13Var) {
        super(p13Var);
        this.c = us4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.f(null, this);
    }
}
