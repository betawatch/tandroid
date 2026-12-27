// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nm0 extends ve3 {
    public Bitmap a;
    public final /* synthetic */ pm0 b;

    public nm0(pm0 pm0Var) {
        this.b = pm0Var;
    }

    @Override // ve3, q31
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ve3
    public final void release() {
        this.b.o(this);
    }
}
