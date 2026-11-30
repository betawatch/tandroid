// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l83 extends jx2 {
    public Object a;
    public x83 b;
    public eq2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ x83 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.e = x83Var;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
