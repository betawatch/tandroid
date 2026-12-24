// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class q0g implements mwd {
    public transient ajf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        x0g x0gVar = (x0g) this;
        e3 e3Var2 = new e3(x0gVar, x0gVar.c, (byte) 1);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ajf ajfVar = this.a;
        if (ajfVar != null) {
            return ajfVar;
        }
        x0g x0gVar = (x0g) this;
        ajf ajfVar2 = new ajf(x0gVar, x0gVar.c);
        this.a = ajfVar2;
        return ajfVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mwd) {
            return a().equals(((q0g) ((mwd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((ur2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ur2) ((e3) a()).d).toString();
    }
}
