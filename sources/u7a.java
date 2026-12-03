// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u7a extends f31 {
    public int c;

    @Override // x21, ptb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(xtb.yj);
            af0 af0Var = this.a;
            if (af0Var != null && themedColor != this.c) {
                this.c = themedColor;
                af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
