// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ugd extends tgd {
    public ugd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
    }

    @Override // ygd
    public bhd a() {
        return bhd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // ygd
    public fs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new fs3(displayCutout);
    }

    @Override // sgd, ygd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ugd)) {
            return false;
        }
        ugd ugdVar = (ugd) obj;
        return Objects.equals(this.c, ugdVar.c) && Objects.equals(this.g, ugdVar.g) && sgd.B(this.h, ugdVar.h);
    }

    @Override // ygd
    public int hashCode() {
        return this.c.hashCode();
    }
}
