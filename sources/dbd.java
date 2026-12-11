// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class dbd extends cbd {
    public dbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override // hbd
    public kbd a() {
        return kbd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // hbd
    public lr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new lr3(displayCutout);
    }

    @Override // bbd, hbd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbd)) {
            return false;
        }
        dbd dbdVar = (dbd) obj;
        return Objects.equals(this.c, dbdVar.c) && Objects.equals(this.g, dbdVar.g) && bbd.B(this.h, dbdVar.h);
    }

    @Override // hbd
    public int hashCode() {
        return this.c.hashCode();
    }
}
