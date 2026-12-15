// default package

import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ffc implements efc {
    public final Set a;
    public final cc0 b;
    public final ifc c;

    public ffc(Set set, cc0 cc0Var, ifc ifcVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = ifcVar;
    }

    public final hfc a(String str, l64 l64Var, xcc xccVar) {
        Set set = this.a;
        if (set.contains(l64Var)) {
            return new hfc(this.b, str, l64Var, xccVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", l64Var, set));
    }
}
