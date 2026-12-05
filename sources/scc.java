// default package

import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class scc implements rcc {
    public final Set a;
    public final rb0 b;
    public final vcc c;

    public scc(Set set, rb0 rb0Var, vcc vccVar) {
        this.a = set;
        this.b = rb0Var;
        this.c = vccVar;
    }

    public final tcc a(String str, r54 r54Var, kac kacVar) {
        Set set = this.a;
        if (set.contains(r54Var)) {
            return new tcc(this.b, str, r54Var, kacVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", r54Var, set));
    }
}
