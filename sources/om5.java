// default package

import android.view.TextureView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class om5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
