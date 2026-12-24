// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao0 implements vd, l18, u45 {
    public final /* synthetic */ ry0 a;

    public /* synthetic */ ao0(ry0 ry0Var) {
        this.a = ry0Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        return this.a.V(bhdVar);
    }

    @Override // u45
    public final int i() {
        return p0c.u0(p0c.b5, this.a.H0);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        this.a.dismiss();
        e35.c1(false, null);
    }
}
