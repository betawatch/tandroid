// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class op4 extends xy2 {
    public pp4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ pp4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op4(pp4 pp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = pp4Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
