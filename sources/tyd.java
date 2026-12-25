// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class tyd implements z5e {
    public transient swd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        vyd vydVar = (vyd) this;
        e3 e3Var2 = new e3(vydVar, vydVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        swd swdVar = this.a;
        if (swdVar != null) {
            return swdVar;
        }
        vyd vydVar = (vyd) this;
        swd swdVar2 = new swd(vydVar, vydVar.c);
        this.a = swdVar2;
        return swdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z5e) {
            return a().equals(((tyd) ((z5e) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((cu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cu2) ((e3) a()).d).toString();
    }
}
