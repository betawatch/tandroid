// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
