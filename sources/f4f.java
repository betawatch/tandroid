// default package

import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f4f implements e4f {
    public final Set a;
    public final vc0 b;
    public final h4f c;

    public f4f(Set set, vc0 vc0Var, h4f h4fVar) {
        this.a = set;
        this.b = vc0Var;
        this.c = h4fVar;
    }

    public final g4f a(String str, w64 w64Var, g1f g1fVar) {
        Set set = this.a;
        if (set.contains(w64Var)) {
            return new g4f(this.b, str, w64Var, g1fVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", w64Var, set));
    }
}
