// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class lbd extends kbd {
    public lbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override // pbd
    public sbd a() {
        return sbd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // pbd
    public mr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new mr3(displayCutout);
    }

    @Override // jbd, pbd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbd)) {
            return false;
        }
        lbd lbdVar = (lbd) obj;
        return Objects.equals(this.c, lbdVar.c) && Objects.equals(this.g, lbdVar.g) && jbd.B(this.h, lbdVar.h);
    }

    @Override // pbd
    public int hashCode() {
        return this.c.hashCode();
    }
}
