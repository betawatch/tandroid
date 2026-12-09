// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class el0 extends dc3 {
    public Bitmap a;
    public final /* synthetic */ gl0 b;

    public el0(gl0 gl0Var) {
        this.b = gl0Var;
    }

    @Override // dc3, f21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // dc3
    public final void release() {
        this.b.o(this);
    }
}
