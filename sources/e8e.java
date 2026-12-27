// default package

import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e8e implements d8e {
    public final Set a;
    public final ld0 b;
    public final g8e c;

    public e8e(Set set, ld0 ld0Var, g8e g8eVar) {
        this.a = set;
        this.b = ld0Var;
        this.c = g8eVar;
    }

    public final f8e a(String str, ka4 ka4Var, p5e p5eVar) {
        Set set = this.a;
        if (set.contains(ka4Var)) {
            return new f8e(this.b, str, ka4Var, p5eVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", ka4Var, set));
    }
}
