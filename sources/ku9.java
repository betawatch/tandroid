// default package

import android.view.Surface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ku9 implements iv9 {
    public final /* synthetic */ vu9 a;

    public ku9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override // iv9
    public final void a(int i, int i2) {
        hl.d3(new ht(this, i / i2, (byte) 4));
    }

    @Override // iv9
    public final boolean b() {
        return true;
    }

    @Override // iv9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
