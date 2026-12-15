// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class r0a extends rz2 {
    public wha a;
    public gq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ wha d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0a(wha whaVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = whaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.a0(this);
    }
}
