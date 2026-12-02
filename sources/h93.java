// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class h93 extends ey2 {
    public u93 a;
    public jn7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ u93 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = u93Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
