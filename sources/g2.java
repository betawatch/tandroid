// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g2 extends rz2 {
    public a1a a;
    public /* synthetic */ Object b;
    public final /* synthetic */ uz8 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(uz8 uz8Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = uz8Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
