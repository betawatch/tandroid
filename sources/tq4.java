// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tq4 extends rz2 {
    public uq4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ uq4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq4(uq4 uq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.d = uq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
