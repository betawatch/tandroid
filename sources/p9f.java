// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class p9f extends o9f {
    public p9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
    }

    @Override // t9f
    public w9f a() {
        return w9f.h(null, this.c.consumeDisplayCutout());
    }

    @Override // t9f
    public sv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new sv3(displayCutout);
    }

    @Override // n9f, t9f
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9f)) {
            return false;
        }
        p9f p9fVar = (p9f) obj;
        return Objects.equals(this.c, p9fVar.c) && Objects.equals(this.g, p9fVar.g) && n9f.B(this.h, p9fVar.h);
    }

    @Override // t9f
    public int hashCode() {
        return this.c.hashCode();
    }
}
