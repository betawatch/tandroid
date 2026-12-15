// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fl0 extends pc3 {
    public Bitmap a;
    public final /* synthetic */ hl0 b;

    public fl0(hl0 hl0Var) {
        this.b = hl0Var;
    }

    @Override // pc3, f21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // pc3
    public final void release() {
        this.b.o(this);
    }
}
