// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tc3 extends w13 {
    public Object a;
    public Object b;
    public Object c;
    public fp9 d;
    public rd3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ uc3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc3(uc3 uc3Var, w13 w13Var) {
        super(w13Var);
        this.h = uc3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
