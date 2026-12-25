// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class i9b implements ea5, fa5 {
    public final /* synthetic */ q9b a;

    @Override // fa5
    public final int i() {
        return this.a.U0();
    }

    @Override // ea5
    public final void l(int i) {
        q9b q9bVar = this.a;
        ox3 ox3Var = q9bVar.l2;
        if (Build.VERSION.SDK_INT < 31 || ox3Var == null) {
            return;
        }
        if (pge.a(i, 4)) {
            ox3Var.h(q9bVar.Y0.e());
        }
        ox3Var.e(q9bVar.q2, q9bVar.b.getWidth(), q9bVar.b.getHeight());
    }
}
