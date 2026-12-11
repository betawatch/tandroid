// default package

import android.view.TextureView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class go5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
