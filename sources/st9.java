// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class st9 {
    public final Resources a;
    public final Resources.Theme b;

    public st9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && st9.class == obj.getClass()) {
            st9 st9Var = (st9) obj;
            if (this.a.equals(st9Var.a) && Objects.equals(this.b, st9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
