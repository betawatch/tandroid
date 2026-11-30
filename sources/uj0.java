// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uj0 extends da3 {
    public Bitmap a;
    public final /* synthetic */ wj0 b;

    public uj0(wj0 wj0Var) {
        this.b = wj0Var;
    }

    @Override // da3, x01
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // da3
    public final void release() {
        this.b.o(this);
    }
}
