// default package

import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mqc implements lqc {
    public final Set a;
    public final nd0 b;
    public final oqc c;

    public mqc(Set set, nd0 nd0Var, oqc oqcVar) {
        this.a = set;
        this.b = nd0Var;
        this.c = oqcVar;
    }

    public final nqc a(String str, ra4 ra4Var, xnc xncVar) {
        Set set = this.a;
        if (set.contains(ra4Var)) {
            return new nqc(this.b, str, ra4Var, xncVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", ra4Var, set));
    }
}
