// default package

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mw7 extends z2 {
    public transient lw7 h;

    @Override // z2, r3
    public final Map d() {
        Map map = this.e;
        return map instanceof NavigableMap ? new g3(this, (NavigableMap) map) : map instanceof SortedMap ? new j3(this, (SortedMap) map) : new e3(this, map, (byte) 0);
    }

    @Override // z2, r3
    public final Set f() {
        Map map = this.e;
        return map instanceof NavigableMap ? new h3(this, (NavigableMap) map) : map instanceof SortedMap ? new k3(this, (SortedMap) map) : new f3(this, map);
    }

    @Override // z2
    public final Collection m() {
        return (List) this.h.get();
    }
}
