// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j9d {
    public final go a;
    public final j94 b;

    public /* synthetic */ j9d(go goVar, j94 j94Var) {
        this.a = goVar;
        this.b = j94Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j9d)) {
            return false;
        }
        j9d j9dVar = (j9d) obj;
        return txe.a(this.a, j9dVar.a) && txe.a(this.b, j9dVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        rn4 rn4Var = new rn4(this);
        rn4Var.a(this.a, "key");
        rn4Var.a(this.b, "feature");
        return rn4Var.toString();
    }
}
