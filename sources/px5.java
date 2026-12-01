// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
