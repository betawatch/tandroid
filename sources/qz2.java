// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz2 implements qs4, vv7 {
    public final /* synthetic */ vz2 a;

    public /* synthetic */ qz2(vz2 vz2Var) {
        this.a = vz2Var;
    }

    @Override // qs4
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

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        WindowInsets g = f8dVar.g();
        vz2 vz2Var = this.a;
        vz2Var.m0(g);
        vz2Var.P1.a(f8dVar.a.f(8).d > 0, true);
        return f8d.b;
    }
}
