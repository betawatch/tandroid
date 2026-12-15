// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p0b implements h45, i45 {
    public final /* synthetic */ x0b a;

    @Override // i45
    public final int h() {
        return this.a.T0();
    }

    @Override // h45
    public final void q(int i) {
        x0b x0bVar = this.a;
        st3 st3Var = x0bVar.i2;
        if (Build.VERSION.SDK_INT < 31 || st3Var == null) {
            return;
        }
        if (j4e.a(i, 4)) {
            st3Var.h(x0bVar.V0.e());
        }
        st3Var.e(x0bVar.n2, x0bVar.b.getWidth(), x0bVar.b.getHeight());
    }
}
