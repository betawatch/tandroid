// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
