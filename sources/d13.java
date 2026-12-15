// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d13 implements pu4, vz7 {
    public final /* synthetic */ i13 a;

    public /* synthetic */ d13(i13 i13Var) {
        this.a = i13Var;
    }

    @Override // pu4
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        i13 i13Var = this.a;
        if (i13Var.c2 != min) {
            i13Var.c2 = min;
            i13Var.O1.a(min);
            i13Var.Y1.postOnAnimation(new pe2(i13Var, (byte) 20));
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        WindowInsets g = nddVar.g();
        i13 i13Var = this.a;
        i13Var.m0(g);
        i13Var.P1.a(nddVar.a.f(8).d > 0, true);
        return ndd.b;
    }
}
