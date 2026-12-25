// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bja implements fa5, ea5 {
    public final /* synthetic */ cja a;

    public /* synthetic */ bja(cja cjaVar) {
        this.a = cjaVar;
    }

    @Override // fa5
    public final int i() {
        return d7c.u0(d7c.X5, this.a.K0);
    }

    @Override // ea5
    public final void l(int i) {
        cja cjaVar = this.a;
        ox3 ox3Var = cjaVar.f2;
        if (Build.VERSION.SDK_INT < 31 || ox3Var == null) {
            return;
        }
        if (pge.a(i, 4)) {
            ox3Var.h(cjaVar.Y0.e());
        }
        ox3Var.e(cjaVar.h2, cjaVar.b.getWidth(), cjaVar.b.getHeight());
    }
}
