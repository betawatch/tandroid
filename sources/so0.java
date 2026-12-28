// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements re, c08, z55 {
    public final /* synthetic */ dz0 a;

    public /* synthetic */ so0(dz0 dz0Var) {
        this.a = dz0Var;
    }

    @Override // z55
    public final int k() {
        return aje.u0(aje.b5, this.a.K0);
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        return this.a.V(g0gVar);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        this.a.dismiss();
        z35.c1(false, null);
    }
}
