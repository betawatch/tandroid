// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b16 extends fdc {
    public final /* synthetic */ dw4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b16(Iterator it, dw4 dw4Var) {
        super(it);
        this.b = dw4Var;
    }

    @Override // fdc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
