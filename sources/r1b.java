// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r1b extends w13 {
    public String a;
    public p1b b;
    public /* synthetic */ Object c;
    public final /* synthetic */ s1b d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1b(s1b s1bVar, v13 v13Var) {
        super(v13Var);
        this.d = s1bVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
