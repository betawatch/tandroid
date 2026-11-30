// default package

import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i5a implements k05, j05 {
    public final /* synthetic */ j5a a;

    public /* synthetic */ i5a(j5a j5aVar) {
        this.a = j5aVar;
    }

    @Override // k05
    public final int g() {
        return xrb.v0(xrb.d6, this.a.J0);
    }

    @Override // j05
    public final void j(int i) {
        j5a j5aVar = this.a;
        gr3 gr3Var = j5aVar.g2;
        if (Build.VERSION.SDK_INT < 31 || gr3Var == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            gr3Var.h(j5aVar.X0.e());
        }
        gr3Var.e(j5aVar.i2, j5aVar.b.getWidth(), j5aVar.b.getHeight());
    }
}
