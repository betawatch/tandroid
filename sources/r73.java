// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r73 {
    public final c79 a;
    public final boolean b;

    public r73(c79 c79Var, boolean z) {
        this.a = c79Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r73) {
            r73 r73Var = (r73) obj;
            if (r73Var.a.equals(this.a) && r73Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
