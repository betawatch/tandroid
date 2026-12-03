// default package

import android.view.TextureView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public abstract class qm5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (om5.c) {
            om5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (om5.c) {
            om5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
