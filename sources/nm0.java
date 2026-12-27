// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nm0 extends ue3 {
    public Bitmap a;
    public final /* synthetic */ pm0 b;

    public nm0(pm0 pm0Var) {
        this.b = pm0Var;
    }

    @Override // ue3, p31
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ue3
    public final void release() {
        this.b.o(this);
    }
}
