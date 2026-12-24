// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class kqd extends jqd {
    public kqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
    }

    @Override // oqd
    public rqd a() {
        return rqd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // oqd
    public yv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new yv3(displayCutout);
    }

    @Override // iqd, oqd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kqd)) {
            return false;
        }
        kqd kqdVar = (kqd) obj;
        return Objects.equals(this.c, kqdVar.c) && Objects.equals(this.g, kqdVar.g) && iqd.B(this.h, kqdVar.h);
    }

    @Override // oqd
    public int hashCode() {
        return this.c.hashCode();
    }
}
