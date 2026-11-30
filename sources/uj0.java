// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uj0 extends ga3 {
    public Bitmap a;
    public final /* synthetic */ wj0 b;

    public uj0(wj0 wj0Var) {
        this.b = wj0Var;
    }

    @Override // ga3, x01
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ga3
    public final void release() {
        this.b.o(this);
    }
}
