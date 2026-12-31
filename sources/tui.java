// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class tui implements wqg {
    public transient fdi a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var != null) {
            return f3Var;
        }
        avi aviVar = (avi) this;
        f3 f3Var2 = new f3(aviVar, aviVar.c, (byte) 1);
        this.b = f3Var2;
        return f3Var2;
    }

    public final Set b() {
        fdi fdiVar = this.a;
        if (fdiVar != null) {
            return fdiVar;
        }
        avi aviVar = (avi) this;
        fdi fdiVar2 = new fdi(aviVar, aviVar.c);
        this.a = fdiVar2;
        return fdiVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wqg) {
            return a().equals(((tui) ((wqg) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((sp2) ((f3) a()).d).hashCode();
    }

    public final String toString() {
        return ((sp2) ((f3) a()).d).toString();
    }
}
