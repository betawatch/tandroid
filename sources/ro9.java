// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ro9 {
    public final Resources a;
    public final Resources.Theme b;

    public ro9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ro9.class == obj.getClass()) {
            ro9 ro9Var = (ro9) obj;
            if (this.a.equals(ro9Var.a) && Objects.equals(this.b, ro9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
