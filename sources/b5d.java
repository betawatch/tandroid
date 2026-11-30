// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class b5d extends a5d {
    public b5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
    }

    @Override // f5d
    public i5d a() {
        return i5d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // f5d
    public mp3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new mp3(displayCutout);
    }

    @Override // z4d, f5d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5d)) {
            return false;
        }
        b5d b5dVar = (b5d) obj;
        return Objects.equals(this.c, b5dVar.c) && Objects.equals(this.g, b5dVar.g) && z4d.B(this.h, b5dVar.h);
    }

    @Override // f5d
    public int hashCode() {
        return this.c.hashCode();
    }
}
