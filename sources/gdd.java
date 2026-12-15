// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class gdd extends fdd {
    public gdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override // kdd
    public ndd a() {
        return ndd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // kdd
    public bs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bs3(displayCutout);
    }

    @Override // edd, kdd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdd)) {
            return false;
        }
        gdd gddVar = (gdd) obj;
        return Objects.equals(this.c, gddVar.c) && Objects.equals(this.g, gddVar.g) && edd.B(this.h, gddVar.h);
    }

    @Override // kdd
    public int hashCode() {
        return this.c.hashCode();
    }
}
