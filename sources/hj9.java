// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hj9 {
    public final Resources a;
    public final Resources.Theme b;

    public hj9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hj9.class == obj.getClass()) {
            hj9 hj9Var = (hj9) obj;
            if (this.a.equals(hj9Var.a) && Objects.equals(this.b, hj9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
