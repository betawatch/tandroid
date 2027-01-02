// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mn4 extends jw2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ cu3 c;
    public jn4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn4(cu3 cu3Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = cu3Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.q(null, this);
    }
}
