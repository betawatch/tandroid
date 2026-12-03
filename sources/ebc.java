// default package

import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ebc implements dbc {
    public final Set a;
    public final rb0 b;
    public final gbc c;

    public ebc(Set set, rb0 rb0Var, gbc gbcVar) {
        this.a = set;
        this.b = rb0Var;
        this.c = gbcVar;
    }

    public final fbc a(String str, r54 r54Var, w8c w8cVar) {
        Set set = this.a;
        if (set.contains(r54Var)) {
            return new fbc(this.b, str, r54Var, w8cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", r54Var, set));
    }
}
