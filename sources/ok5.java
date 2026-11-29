// default package

import android.view.TextureView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class ok5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
