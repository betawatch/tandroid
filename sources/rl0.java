// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rl0 extends yb3 {
    public Bitmap a;
    public final /* synthetic */ tl0 b;

    public rl0(tl0 tl0Var) {
        this.b = tl0Var;
    }

    @Override // yb3, o21
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // yb3
    public final void release() {
        this.b.o(this);
    }
}
