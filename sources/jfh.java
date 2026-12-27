// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jfh {
    public final gfh a;
    public final Integer b;

    public /* synthetic */ jfh(l8b l8bVar) {
        this.a = (gfh) l8bVar.b;
        this.b = (Integer) l8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jfh)) {
            return false;
        }
        jfh jfhVar = (jfh) obj;
        return a3h.a(this.a, jfhVar.a) && a3h.a(this.b, jfhVar.b) && a3h.a(null, null) && a3h.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
