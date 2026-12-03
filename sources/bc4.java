// default package

import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bc4 extends TextView {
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
