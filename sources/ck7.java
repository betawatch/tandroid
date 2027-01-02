// default package

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ck7 extends a3 {
    public transient bk7 h;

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
