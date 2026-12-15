// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ka3 extends rz2 {
    public wha a;
    public /* synthetic */ Object b;
    public final /* synthetic */ wha c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(wha whaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = whaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.l(this);
    }
}
