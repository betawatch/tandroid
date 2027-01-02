// default package

import android.content.res.Resources;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class je9 {
    public final Resources a;
    public final Resources.Theme b;

    public je9(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && je9.class == obj.getClass()) {
            je9 je9Var = (je9) obj;
            if (this.a.equals(je9Var.a) && Objects.equals(this.b, je9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
