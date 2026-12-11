// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class cvf implements xqd {
    public transient ldf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        jvf jvfVar = (jvf) this;
        e3 e3Var2 = new e3(jvfVar, jvfVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ldf ldfVar = this.a;
        if (ldfVar != null) {
            return ldfVar;
        }
        jvf jvfVar = (jvf) this;
        ldf ldfVar2 = new ldf(jvfVar, jvfVar.c);
        this.a = ldfVar2;
        return ldfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xqd) {
            return a().equals(((cvf) ((xqd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((kr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((kr2) ((e3) a()).d).toString();
    }
}
