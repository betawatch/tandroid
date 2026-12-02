// default package

import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
