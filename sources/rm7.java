// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rm7 extends r3 implements Serializable {
    public final transient Map e;
    public transient int f;
    public transient qm7 h;

    public rm7(Map map) {
        x1f.f(map.isEmpty());
        this.e = map;
    }

    @Override // r3
    public final void b() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override // r3
    public final Map d() {
        Map map = this.e;
        return map instanceof NavigableMap ? new g3(this, (NavigableMap) map) : map instanceof SortedMap ? new j3(this, (SortedMap) map) : new e3(this, map, (byte) 0);
    }

    @Override // r3
    public final Set f() {
        Map map = this.e;
        return map instanceof NavigableMap ? new h3(this, (NavigableMap) map) : map instanceof SortedMap ? new k3(this, (SortedMap) map) : new f3(this, map);
    }

    @Override // r3
    public final Collection g() {
        return super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new b3(this, (byte) 1);
    }

    @Override // r3
    public final Collection i(Object obj) {
        Collection collection = (Collection) this.e.get(obj);
        if (collection == null) {
            collection = m();
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new i3(this, obj, list, null) : new m3(this, obj, list, (m3) null);
    }

    @Override // r3
    public final int l() {
        return this.f;
    }

    public final Collection m() {
        return (List) this.h.get();
    }
}
