// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r3f {
    public final h3f a;
    public final Integer b;

    public /* synthetic */ r3f(wqb wqbVar) {
        this.a = (h3f) wqbVar.b;
        this.b = (Integer) wqbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3f)) {
            return false;
        }
        r3f r3fVar = (r3f) obj;
        return k3f.a(this.a, r3fVar.a) && k3f.a(this.b, r3fVar.b) && k3f.a(null, null) && k3f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
