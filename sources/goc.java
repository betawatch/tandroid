// default package

import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class goc implements foc {
    public final Set a;
    public final nc0 b;
    public final ioc c;

    public goc(Set set, nc0 nc0Var, ioc iocVar) {
        this.a = set;
        this.b = nc0Var;
        this.c = iocVar;
    }

    public final hoc a(String str, k94 k94Var, tlc tlcVar) {
        Set set = this.a;
        if (set.contains(k94Var)) {
            return new hoc(this.b, str, k94Var, tlcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", k94Var, set));
    }
}
