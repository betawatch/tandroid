// default package

import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n0f implements m0f {
    public final Set a;
    public final vc0 b;
    public final p0f c;

    public n0f(Set set, vc0 vc0Var, p0f p0fVar) {
        this.a = set;
        this.b = vc0Var;
        this.c = p0fVar;
    }

    public final o0f a(String str, v64 v64Var, dye dyeVar) {
        Set set = this.a;
        if (set.contains(v64Var)) {
            return new o0f(this.b, str, v64Var, dyeVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", v64Var, set));
    }
}
