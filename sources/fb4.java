// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fb4 extends c0a {
    public final HashMap e = new HashMap();

    @Override // c0a
    public final zz9 h(Object obj) {
        return (zz9) this.e.get(obj);
    }

    @Override // c0a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
