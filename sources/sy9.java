// default package

import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sy9 implements oz9 {
    public final /* synthetic */ dz9 a;

    public sy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override // oz9
    public final void a(int i, int i2) {
        bm.f3(new fu(this, i / i2, (byte) 4));
    }

    @Override // oz9
    public final boolean b() {
        return true;
    }

    @Override // oz9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
