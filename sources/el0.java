// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class el0 extends kc3 {
    public Bitmap a;
    public final /* synthetic */ gl0 b;

    public el0(gl0 gl0Var) {
        this.b = gl0Var;
    }

    @Override // kc3, c21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // kc3
    public final void release() {
        this.b.o(this);
    }
}
