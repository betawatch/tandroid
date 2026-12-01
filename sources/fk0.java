// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
