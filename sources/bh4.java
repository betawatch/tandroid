// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bh4 extends rz2 {
    public ch4 a;
    public Object b;
    public Object c;
    public nh4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ch4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(ch4 ch4Var, rz2 rz2Var) {
        super(rz2Var);
        this.f = ch4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
