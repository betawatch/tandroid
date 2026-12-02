// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class up4 extends xy2 {
    public pp4 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ pp4 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(pp4 pp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = pp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
