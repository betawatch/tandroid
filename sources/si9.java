// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
