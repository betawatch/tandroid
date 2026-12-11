// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements ud, ty7, v35 {
    public final /* synthetic */ vy0 a;

    public /* synthetic */ co0(vy0 vy0Var) {
        this.a = vy0Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        return this.a.V(kbdVar);
    }

    @Override // v35
    public final int f() {
        return jwb.w0(jwb.h5, this.a.H0);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.a.dismiss();
        d25.a1(false, null);
    }
}
