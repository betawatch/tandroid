// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uta extends w13 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vta b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uta(vta vtaVar, w13 w13Var) {
        super(w13Var);
        this.b = vtaVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
