// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d13 implements qu4, yz7 {
    public final /* synthetic */ i13 a;

    public /* synthetic */ d13(i13 i13Var) {
        this.a = i13Var;
    }

    @Override // qu4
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

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        WindowInsets g = rddVar.g();
        i13 i13Var = this.a;
        i13Var.m0(g);
        i13Var.P1.a(rddVar.a.f(8).d > 0, true);
        return rdd.b;
    }
}
