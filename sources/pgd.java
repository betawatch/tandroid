// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class pgd implements xnd {
    public transient led a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        rgd rgdVar = (rgd) this;
        e3 e3Var2 = new e3(rgdVar, rgdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        led ledVar = this.a;
        if (ledVar != null) {
            return ledVar;
        }
        rgd rgdVar = (rgd) this;
        led ledVar2 = new led(rgdVar, rgdVar.c);
        this.a = ledVar2;
        return ledVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xnd) {
            return a().equals(((pgd) ((xnd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((vp2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((vp2) ((e3) a()).d).toString();
    }
}
