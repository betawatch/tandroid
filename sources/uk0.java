// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uk0 extends cb3 {
    public Bitmap a;
    public final /* synthetic */ wk0 b;

    public uk0(wk0 wk0Var) {
        this.b = wk0Var;
    }

    @Override // cb3, w11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // cb3
    public final void release() {
        this.b.o(this);
    }
}
