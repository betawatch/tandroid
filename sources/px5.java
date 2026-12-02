// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class px5 extends c8c {
    public final /* synthetic */ cu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px5(Iterator it, cu4 cu4Var) {
        super(it);
        this.b = cu4Var;
    }

    @Override // c8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
