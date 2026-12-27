// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fu9 {
    public final Resources a;
    public final Resources.Theme b;

    public fu9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fu9.class == obj.getClass()) {
            fu9 fu9Var = (fu9) obj;
            if (this.a.equals(fu9Var.a) && Objects.equals(this.b, fu9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
