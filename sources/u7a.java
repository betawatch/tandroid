// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
