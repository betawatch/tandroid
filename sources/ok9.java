// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ok9 {
    public final Resources a;
    public final Resources.Theme b;

    public ok9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ok9.class == obj.getClass()) {
            ok9 ok9Var = (ok9) obj;
            if (this.a.equals(ok9Var.a) && Objects.equals(this.b, ok9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
