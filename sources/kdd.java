// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class kdd extends jdd {
    public kdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override // odd
    public rdd a() {
        return rdd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // odd
    public cs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new cs3(displayCutout);
    }

    @Override // idd, odd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kdd)) {
            return false;
        }
        kdd kddVar = (kdd) obj;
        return Objects.equals(this.c, kddVar.c) && Objects.equals(this.g, kddVar.g) && idd.B(this.h, kddVar.h);
    }

    @Override // odd
    public int hashCode() {
        return this.c.hashCode();
    }
}
