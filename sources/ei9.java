// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ei9 {
    public final Resources a;
    public final Resources.Theme b;

    public ei9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ei9.class == obj.getClass()) {
            ei9 ei9Var = (ei9) obj;
            if (this.a.equals(ei9Var.a) && Objects.equals(this.b, ei9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
