// default package

import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jy5 extends u8c {
    public final /* synthetic */ vu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy5(Iterator it, vu4 vu4Var) {
        super(it);
        this.b = vu4Var;
    }

    @Override // u8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
