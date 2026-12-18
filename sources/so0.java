// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements wd, i68, y85 {
    public final /* synthetic */ jz0 a;

    public /* synthetic */ so0(jz0 jz0Var) {
        this.a = jz0Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        return this.a.U(codVar);
    }

    @Override // y85
    public final int h() {
        return j6c.u0(j6c.b5, this.a.K0);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.a.dismiss();
        y65.b1(false, null);
    }
}
