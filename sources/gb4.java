// default package

import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gb4 extends TextView {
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
