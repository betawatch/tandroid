// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class mv4 extends y13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ nv4 c;
    public Object d;
    public jv4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv4(nv4 nv4Var, x13 x13Var) {
        super(x13Var);
        this.c = nv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
