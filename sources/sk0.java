// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sk0 extends tb3 {
    public Bitmap a;
    public final /* synthetic */ uk0 b;

    public sk0(uk0 uk0Var) {
        this.b = uk0Var;
    }

    @Override // tb3, u11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // tb3
    public final void release() {
        this.b.o(this);
    }
}
