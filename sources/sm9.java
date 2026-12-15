// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sm9 {
    public final Resources a;
    public final Resources.Theme b;

    public sm9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sm9.class == obj.getClass()) {
            sm9 sm9Var = (sm9) obj;
            if (this.a.equals(sm9Var.a) && Objects.equals(this.b, sm9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
