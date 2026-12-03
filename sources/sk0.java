// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
