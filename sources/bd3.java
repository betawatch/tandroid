// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bd3 extends w13 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ cd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd3(cd3 cd3Var, v13 v13Var) {
        super(v13Var);
        this.c = cd3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
