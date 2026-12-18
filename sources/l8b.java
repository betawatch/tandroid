// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l8b implements x85, y85 {
    public final /* synthetic */ t8b a;

    @Override // y85
    public final int h() {
        return this.a.T0();
    }

    @Override // x85
    public final void r(int i) {
        t8b t8bVar = this.a;
        jw3 jw3Var = t8bVar.l2;
        if (Build.VERSION.SDK_INT < 31 || jw3Var == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            jw3Var.h(t8bVar.Y0.e());
        }
        jw3Var.e(t8bVar.q2, t8bVar.b.getWidth(), t8bVar.b.getHeight());
    }
}
