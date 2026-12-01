// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fa4 extends hx9 {
    public final HashMap e = new HashMap();

    @Override // hx9
    public final ex9 h(Object obj) {
        return (ex9) this.e.get(obj);
    }

    @Override // hx9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
