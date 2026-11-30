// default package

import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h94 extends xu9 {
    public final HashMap e = new HashMap();

    @Override // xu9
    public final uu9 h(Object obj) {
        return (uu9) this.e.get(obj);
    }

    @Override // xu9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
