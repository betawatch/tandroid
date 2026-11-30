// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oh9 {
    public final Resources a;
    public final Resources.Theme b;

    public oh9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oh9.class == obj.getClass()) {
            oh9 oh9Var = (oh9) obj;
            if (this.a.equals(oh9Var.a) && Objects.equals(this.b, oh9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
