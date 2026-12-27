// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ev9 {
    public final Resources a;
    public final Resources.Theme b;

    public ev9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ev9.class == obj.getClass()) {
            ev9 ev9Var = (ev9) obj;
            if (this.a.equals(ev9Var.a) && Objects.equals(this.b, ev9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
