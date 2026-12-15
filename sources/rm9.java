// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rm9 {
    public final Resources a;
    public final Resources.Theme b;

    public rm9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rm9.class == obj.getClass()) {
            rm9 rm9Var = (rm9) obj;
            if (this.a.equals(rm9Var.a) && Objects.equals(this.b, rm9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
