// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fa3 extends xy2 {
    public na3 a;
    public a6b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ na3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(na3 na3Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = na3Var;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
