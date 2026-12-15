// default package

import android.view.TextureView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class gp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (ep5.c) {
            ep5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ep5.c) {
            ep5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
