// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class bpd extends apd {
    public bpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override // fpd
    public ipd a() {
        return ipd.h(null, this.c.consumeDisplayCutout());
    }

    @Override // fpd
    public wv3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new wv3(displayCutout);
    }

    @Override // zod, fpd
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bpd)) {
            return false;
        }
        bpd bpdVar = (bpd) obj;
        return Objects.equals(this.c, bpdVar.c) && Objects.equals(this.g, bpdVar.g) && zod.B(this.h, bpdVar.h);
    }

    @Override // fpd
    public int hashCode() {
        return this.c.hashCode();
    }
}
