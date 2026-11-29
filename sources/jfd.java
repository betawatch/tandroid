// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class jfd implements rmd {
    public transient fdd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        lfd lfdVar = (lfd) this;
        e3 e3Var2 = new e3(lfdVar, lfdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        fdd fddVar = this.a;
        if (fddVar != null) {
            return fddVar;
        }
        lfd lfdVar = (lfd) this;
        fdd fddVar2 = new fdd(lfdVar, lfdVar.c);
        this.a = fddVar2;
        return fddVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rmd) {
            return a().equals(((jfd) ((rmd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((rq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((rq2) ((e3) a()).d).toString();
    }
}
