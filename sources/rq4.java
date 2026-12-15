// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rq4 extends rz2 {
    public sq4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ sq4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq4(sq4 sq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = sq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
