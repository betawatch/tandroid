// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class tqf implements nmd {
    public transient d9f a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        arf arfVar = (arf) this;
        e3 e3Var2 = new e3(arfVar, arfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        d9f d9fVar = this.a;
        if (d9fVar != null) {
            return d9fVar;
        }
        arf arfVar = (arf) this;
        d9f d9fVar2 = new d9f(arfVar, arfVar.c);
        this.a = d9fVar2;
        return d9fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nmd) {
            return a().equals(((tqf) ((nmd) obj)).a());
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
