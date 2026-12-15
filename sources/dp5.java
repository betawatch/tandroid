// default package

import android.view.TextureView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class dp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
