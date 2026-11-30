// default package

import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sua implements j05, k05 {
    public final /* synthetic */ ava a;

    @Override // k05
    public final int g() {
        return this.a.Z0();
    }

    @Override // j05
    public final void j(int i) {
        ava avaVar = this.a;
        gr3 gr3Var = avaVar.m2;
        if (Build.VERSION.SDK_INT < 31 || gr3Var == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            gr3Var.h(avaVar.X0.e());
        }
        gr3Var.e(avaVar.r2, avaVar.b.getWidth(), avaVar.b.getHeight());
    }
}
