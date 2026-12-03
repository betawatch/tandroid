// default package

import android.view.TextureView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public abstract class pm5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
