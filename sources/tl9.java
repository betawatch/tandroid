// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tl9 {
    public final Resources a;
    public final Resources.Theme b;

    public tl9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tl9.class == obj.getClass()) {
            tl9 tl9Var = (tl9) obj;
            if (this.a.equals(tl9Var.a) && Objects.equals(this.b, tl9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
