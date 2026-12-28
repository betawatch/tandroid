// default package

import android.view.TextureView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class hp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (fp5.c) {
            fp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (fp5.c) {
            fp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
