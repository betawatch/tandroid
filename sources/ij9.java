// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ij9 {
    public final Resources a;
    public final Resources.Theme b;

    public ij9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ij9.class == obj.getClass()) {
            ij9 ij9Var = (ij9) obj;
            if (this.a.equals(ij9Var.a) && Objects.equals(this.b, ij9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
