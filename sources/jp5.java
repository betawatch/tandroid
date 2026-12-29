// default package

import android.view.TextureView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class jp5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
