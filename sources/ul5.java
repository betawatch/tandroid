// default package

import android.view.TextureView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public abstract class ul5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
