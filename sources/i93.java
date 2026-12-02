// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i93 extends ey2 {
    public Object a;
    public u93 b;
    public yq2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ u93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = u93Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
