// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ul4 extends w13 {
    public wl4 a;
    public cl4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ wl4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul4(wl4 wl4Var, w13 w13Var) {
        super(w13Var);
        this.e = wl4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
