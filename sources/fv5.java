// default package

import android.view.TextureView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class fv5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
