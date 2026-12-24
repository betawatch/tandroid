// default package

import android.view.TextureView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class rp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
