// default package

import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g8c implements f8c {
    public final Set a;
    public final tb0 b;
    public final i8c c;

    public g8c(Set set, tb0 tb0Var, i8c i8cVar) {
        this.a = set;
        this.b = tb0Var;
        this.c = i8cVar;
    }

    public final h8c a(String str, s44 s44Var, z5c z5cVar) {
        Set set = this.a;
        if (set.contains(s44Var)) {
            return new h8c(this.b, str, s44Var, z5cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", s44Var, set));
    }
}
