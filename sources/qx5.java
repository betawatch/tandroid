// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qx5 extends a8c {
    public final /* synthetic */ du4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx5(Iterator it, du4 du4Var) {
        super(it);
        this.b = du4Var;
    }

    @Override // a8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
