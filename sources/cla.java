// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cla extends rz2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ dla b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cla(dla dlaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = dlaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
