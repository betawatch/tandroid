// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f6a extends o31 {
    public int c;

    @Override // h31, tue
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(ave.qj);
            wf0 wf0Var = this.a;
            if (wf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                wf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
