// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class i7b {
    public final String a;
    public final sr5 b;
    public final sr5 c;
    public final sr5 d;

    public i7b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = sr5.b(hashMap);
        this.c = sr5.b(hashMap2);
        this.d = sr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7b)) {
            return false;
        }
        i7b i7bVar = (i7b) obj;
        return Objects.equals(this.a, i7bVar.a) && this.b.equals(i7bVar.b) && this.c.equals(i7bVar.c) && this.d.equals(i7bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
