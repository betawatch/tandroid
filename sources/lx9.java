// default package

import android.view.Surface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lx9 implements iy9 {
    public final /* synthetic */ wx9 a;

    public lx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override // iy9
    public final void a(int i, int i2) {
        pl.e3(new vt(this, i / i2, (byte) 4));
    }

    @Override // iy9
    public final boolean b() {
        return true;
    }

    @Override // iy9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
