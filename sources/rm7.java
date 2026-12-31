// default package

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rm7 extends a3 {
    public transient qm7 h;

    @Override // a3, s3
    public final Map d() {
        Map map = this.e;
        return map instanceof NavigableMap ? new h3(this, (NavigableMap) map) : map instanceof SortedMap ? new k3(this, (SortedMap) map) : new f3(this, map, (byte) 0);
    }

    @Override // a3, s3
    public final Set f() {
        Map map = this.e;
        return map instanceof NavigableMap ? new i3(this, (NavigableMap) map) : map instanceof SortedMap ? new l3(this, (SortedMap) map) : new g3(this, map);
    }

    @Override // a3
    public final Collection m() {
        return (List) this.h.get();
    }
}
