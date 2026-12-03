// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ij9 {
    public final Resources a;
    public final Resources.Theme b;

    public ij9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ij9.class == obj.getClass()) {
            ij9 ij9Var = (ij9) obj;
            if (this.a.equals(ij9Var.a) && Objects.equals(this.b, ij9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
