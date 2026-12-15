// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class um9 {
    public final Resources a;
    public final Resources.Theme b;

    public um9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && um9.class == obj.getClass()) {
            um9 um9Var = (um9) obj;
            if (this.a.equals(um9Var.a) && Objects.equals(this.b, um9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
