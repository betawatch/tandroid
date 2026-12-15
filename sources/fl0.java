// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
