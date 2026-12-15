// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class idd extends hdd {
    public idd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override // mdd
    public pdd a() {
        return pdd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // mdd
    public cs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new cs3(displayCutout);
    }

    @Override // gdd, mdd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof idd)) {
            return false;
        }
        idd iddVar = (idd) obj;
        return Objects.equals(this.c, iddVar.c) && Objects.equals(this.g, iddVar.g) && gdd.B(this.h, iddVar.h);
    }

    @Override // mdd
    public int hashCode() {
        return this.c.hashCode();
    }
}
