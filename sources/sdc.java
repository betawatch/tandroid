// default package

import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sdc implements rdc {
    public final Set a;
    public final bc0 b;
    public final udc c;

    public sdc(Set set, bc0 bc0Var, udc udcVar) {
        this.a = set;
        this.b = bc0Var;
        this.c = udcVar;
    }

    public final tdc a(String str, z54 z54Var, kbc kbcVar) {
        Set set = this.a;
        if (set.contains(z54Var)) {
            return new tdc(this.b, str, z54Var, kbcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", z54Var, set));
    }
}
