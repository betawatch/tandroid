// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
