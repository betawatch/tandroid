// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz2 implements rs4, uv7 {
    public final /* synthetic */ vz2 a;

    public /* synthetic */ qz2(vz2 vz2Var) {
        this.a = vz2Var;
    }

    @Override // rs4
    public final void a(int i) {
        int min = Math.min(i, gl.M(144.0f));
        if (i > 0) {
            min -= gl.M(8.0f);
        }
        vz2 vz2Var = this.a;
        if (vz2Var.c2 != min) {
            vz2Var.c2 = min;
            vz2Var.O1.a(min);
            vz2Var.Y1.postOnAnimation(new od2(vz2Var, (byte) 20));
        }
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        WindowInsets g = e8dVar.g();
        vz2 vz2Var = this.a;
        vz2Var.m0(g);
        vz2Var.P1.a(e8dVar.a.f(8).d > 0, true);
        return e8d.b;
    }
}
