// default package

import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tb4 extends i1a {
    public final HashMap e = new HashMap();

    @Override // i1a
    public final f1a h(Object obj) {
        return (f1a) this.e.get(obj);
    }

    @Override // i1a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
