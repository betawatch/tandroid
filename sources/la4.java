// default package

import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class la4 extends TextView {
    public boolean a;
    public boolean b;

    @Override // android.view.View
    public final void requestLayout() {
        if (this.b) {
            invalidate();
        } else {
            super.requestLayout();
        }
    }
}
