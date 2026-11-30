// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h83 extends jx2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ i83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h83(i83 i83Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = i83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
