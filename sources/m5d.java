// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class m5d extends l5d {
    public m5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
    }

    @Override // q5d
    public t5d a() {
        return t5d.h(null, this.c.consumeDisplayCutout());
    }

    @Override // q5d
    public jq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jq3(displayCutout);
    }

    @Override // k5d, q5d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5d)) {
            return false;
        }
        m5d m5dVar = (m5d) obj;
        return Objects.equals(this.c, m5dVar.c) && Objects.equals(this.g, m5dVar.g) && k5d.B(this.h, m5dVar.h);
    }

    @Override // q5d
    public int hashCode() {
        return this.c.hashCode();
    }
}
