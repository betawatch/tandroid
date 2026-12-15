// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class paa implements i45, h45 {
    public final /* synthetic */ qaa a;

    public /* synthetic */ paa(qaa qaaVar) {
        this.a = qaaVar;
    }

    @Override // i45
    public final int h() {
        return cyb.u0(cyb.X5, this.a.H0);
    }

    @Override // h45
    public final void q(int i) {
        qaa qaaVar = this.a;
        st3 st3Var = qaaVar.c2;
        if (Build.VERSION.SDK_INT < 31 || st3Var == null) {
            return;
        }
        if (j4e.a(i, 4)) {
            st3Var.h(qaaVar.V0.e());
        }
        st3Var.e(qaaVar.e2, qaaVar.b.getWidth(), qaaVar.b.getHeight());
    }
}
