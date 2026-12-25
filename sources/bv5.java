// default package

import android.view.TextureView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class bv5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
