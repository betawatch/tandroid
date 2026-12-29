// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rn9 {
    public final Resources a;
    public final Resources.Theme b;

    public rn9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rn9.class == obj.getClass()) {
            rn9 rn9Var = (rn9) obj;
            if (this.a.equals(rn9Var.a) && Objects.equals(this.b, rn9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
