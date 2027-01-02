// default package

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class fbg extends ebg {
    public fbg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar, windowInsets);
    }

    @Override // jbg
    public mbg a() {
        return mbg.h(null, this.c.consumeDisplayCutout());
    }

    @Override // jbg
    public tp3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new tp3(displayCutout);
    }

    @Override // dbg, jbg
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbg)) {
            return false;
        }
        fbg fbgVar = (fbg) obj;
        return Objects.equals(this.c, fbgVar.c) && Objects.equals(this.g, fbgVar.g) && dbg.B(this.h, fbgVar.h);
    }

    @Override // jbg
    public int hashCode() {
        return this.c.hashCode();
    }
}
