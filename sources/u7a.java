// default package

import android.view.Surface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u7a implements r8a {
    public final /* synthetic */ f8a a;

    public u7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override // r8a
    public final void a(int i, int i2) {
        cn.g3(new iv(this, i / i2, (byte) 5));
    }

    @Override // r8a
    public final boolean b() {
        return true;
    }

    @Override // r8a
    public final Surface getSurface() {
        return this.a.u0;
    }
}
