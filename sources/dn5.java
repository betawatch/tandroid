// default package

import android.view.TextureView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class dn5 extends TextureView {
    @Override // android.view.View
    public void invalidate() {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
