// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n2h {
    public final d2h a;
    public final Integer b;

    public /* synthetic */ n2h(x5b x5bVar) {
        this.a = (d2h) x5bVar.b;
        this.b = (Integer) x5bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n2h)) {
            return false;
        }
        n2h n2hVar = (n2h) obj;
        return a3h.a(this.a, n2hVar.a) && a3h.a(this.b, n2hVar.b) && a3h.a(null, null) && a3h.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
