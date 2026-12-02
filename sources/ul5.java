// default package

import android.view.TextureView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
