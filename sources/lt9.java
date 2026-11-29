// default package

import android.view.Surface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lt9 implements ju9 {
    public final /* synthetic */ wt9 a;

    public lt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override // ju9
    public final void a(int i, int i2) {
        hm.c3(new iu(this, i / i2, (byte) 4));
    }

    @Override // ju9
    public final boolean b() {
        return true;
    }

    @Override // ju9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
