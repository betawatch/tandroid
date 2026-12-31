// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class jbg extends ibg {
    public jbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override // nbg
    public qbg a() {
        return qbg.h(null, this.c.consumeDisplayCutout());
    }

    @Override // nbg
    public cr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new cr3(displayCutout);
    }

    @Override // hbg, nbg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jbg)) {
            return false;
        }
        jbg jbgVar = (jbg) obj;
        return Objects.equals(this.c, jbgVar.c) && Objects.equals(this.g, jbgVar.g) && hbg.B(this.h, jbgVar.h);
    }

    @Override // nbg
    public int hashCode() {
        return this.c.hashCode();
    }
}
