// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fd3 extends w13 {
    public Object a;
    public rd3 b;
    public mu2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ rd3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd3(rd3 rd3Var, w13 w13Var) {
        super(w13Var);
        this.e = rd3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
