// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rg9 {
    public final Resources a;
    public final Resources.Theme b;

    public rg9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rg9.class == obj.getClass()) {
            rg9 rg9Var = (rg9) obj;
            if (this.a.equals(rg9Var.a) && Objects.equals(this.b, rg9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
