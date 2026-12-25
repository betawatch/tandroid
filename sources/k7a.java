// default package

import android.view.Surface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class k7a implements r8a {
    public final l7a a;
    public final r8a b;

    public k7a(l7a l7aVar, r8a r8aVar) {
        this.a = l7aVar;
        this.b = r8aVar;
    }

    @Override // r8a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cn.g3(new ov9(this, (byte) 16));
        }
        this.b.a(i, i2);
    }

    @Override // r8a
    public final boolean b() {
        return this.b.b();
    }

    @Override // r8a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
