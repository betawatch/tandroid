// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class chd {
    public final hp a;
    public final vb4 b;

    public /* synthetic */ chd(hp hpVar, vb4 vb4Var) {
        this.a = hpVar;
        this.b = vb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof chd)) {
            return false;
        }
        chd chdVar = (chd) obj;
        return x5f.a(this.a, chdVar.a) && x5f.a(this.b, chdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        vt4 vt4Var = new vt4(this);
        vt4Var.e(this.a, "key");
        vt4Var.e(this.b, "feature");
        return vt4Var.toString();
    }
}
