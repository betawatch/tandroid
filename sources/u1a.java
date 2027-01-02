// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u1a extends i31 {
    public int c;

    @Override // c31, xue
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(eve.qj);
            vf0 vf0Var = this.a;
            if (vf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                vf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
