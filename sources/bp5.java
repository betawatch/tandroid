// default package

import android.view.TextureView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class bp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
