// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f4g {
    public final ghh a;
    public final Boolean b;
    public final goh c;

    public /* synthetic */ f4g(nof nofVar) {
        this.a = (ghh) nofVar.b;
        this.b = (Boolean) nofVar.c;
        this.c = (goh) nofVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f4g)) {
            return false;
        }
        f4g f4gVar = (f4g) obj;
        return a3h.a(this.a, f4gVar.a) && a3h.a(this.b, f4gVar.b) && a3h.a(null, null) && a3h.a(this.c, f4gVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
