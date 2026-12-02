// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class si9 {
    public final Resources a;
    public final Resources.Theme b;

    public si9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && si9.class == obj.getClass()) {
            si9 si9Var = (si9) obj;
            if (this.a.equals(si9Var.a) && Objects.equals(this.b, si9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
