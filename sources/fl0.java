// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fl0 extends bc3 {
    public Bitmap a;
    public final /* synthetic */ hl0 b;

    public fl0(hl0 hl0Var) {
        this.b = hl0Var;
    }

    @Override // bc3, f21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // bc3
    public final void release() {
        this.b.o(this);
    }
}
