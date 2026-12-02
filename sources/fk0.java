// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
