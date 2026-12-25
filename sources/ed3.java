// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ed3 extends w13 {
    public rd3 a;
    public ix7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ rd3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed3(rd3 rd3Var, w13 w13Var) {
        super(w13Var);
        this.d = rd3Var;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
