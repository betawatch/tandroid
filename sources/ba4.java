// default package

import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ba4 extends hv9 {
    public final HashMap e = new HashMap();

    @Override // hv9
    public final ev9 h(Object obj) {
        return (ev9) this.e.get(obj);
    }

    @Override // hv9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
