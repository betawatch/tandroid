// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pv4 extends w13 {
    public qv4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ qv4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv4(qv4 qv4Var, v13 v13Var) {
        super(v13Var);
        this.c = qv4Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
