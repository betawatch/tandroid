// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
