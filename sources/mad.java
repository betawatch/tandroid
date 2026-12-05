// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class mad extends lad {
    public mad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
    }

    @Override // qad
    public tad a() {
        return tad.h(null, this.c.consumeDisplayCutout());
    }

    @Override // qad
    public er3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new er3(displayCutout);
    }

    @Override // kad, qad
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mad)) {
            return false;
        }
        mad madVar = (mad) obj;
        return Objects.equals(this.c, madVar.c) && Objects.equals(this.g, madVar.g) && kad.B(this.h, madVar.h);
    }

    @Override // qad
    public int hashCode() {
        return this.c.hashCode();
    }
}
