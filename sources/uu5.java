// default package

import android.view.TextureView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class uu5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (su5.c) {
            su5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (su5.c) {
            su5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
