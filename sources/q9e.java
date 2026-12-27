// default package

import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q9e implements p9e {
    public final Set a;
    public final ld0 b;
    public final s9e c;

    public q9e(Set set, ld0 ld0Var, s9e s9eVar) {
        this.a = set;
        this.b = ld0Var;
        this.c = s9eVar;
    }

    public final r9e a(String str, la4 la4Var, b7e b7eVar) {
        Set set = this.a;
        if (set.contains(la4Var)) {
            return new r9e(this.b, str, la4Var, b7eVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", la4Var, set));
    }
}
