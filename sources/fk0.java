// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fk0 extends ab3 {
    public Bitmap a;
    public final /* synthetic */ hk0 b;

    public fk0(hk0 hk0Var) {
        this.b = hk0Var;
    }

    @Override // ab3, i11
    public final void clear() {
        this.a = null;
        super.clear();
    }

    @Override // ab3
    public final void release() {
        this.b.o(this);
    }
}
