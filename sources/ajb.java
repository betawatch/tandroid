// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ajb extends w13 {
    public bjb a;
    public hv4 b;
    public cjb c;
    public e86 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ bjb h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajb(bjb bjbVar, v13 v13Var) {
        super(v13Var);
        this.h = bjbVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.e(null, this);
        return r23.a;
    }
}
