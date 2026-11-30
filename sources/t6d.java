// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class t6d extends s6d {
    public t6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override // x6d
    public a7d a() {
        return a7d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // x6d
    public pp3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new pp3(displayCutout);
    }

    @Override // r6d, x6d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6d)) {
            return false;
        }
        t6d t6dVar = (t6d) obj;
        return Objects.equals(this.c, t6dVar.c) && Objects.equals(this.g, t6dVar.g) && r6d.B(this.h, t6dVar.h);
    }

    @Override // x6d
    public int hashCode() {
        return this.c.hashCode();
    }
}
