// default package

import android.view.TextureView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class tj5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
