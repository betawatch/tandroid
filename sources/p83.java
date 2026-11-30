// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p83 extends jx2 {
    public x83 a;
    public w2b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ x83 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p83(x83 x83Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = x83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
