// default package

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class shd implements bpd {
    public transient ofd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var != null) {
            return e3Var;
        }
        uhd uhdVar = (uhd) this;
        e3 e3Var2 = new e3(uhdVar, uhdVar.c, (byte) 2);
        this.b = e3Var2;
        return e3Var2;
    }

    public final Set b() {
        ofd ofdVar = this.a;
        if (ofdVar != null) {
            return ofdVar;
        }
        uhd uhdVar = (uhd) this;
        ofd ofdVar2 = new ofd(uhdVar, uhdVar.c);
        this.a = ofdVar2;
        return ofdVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpd) {
            return a().equals(((shd) ((bpd) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
