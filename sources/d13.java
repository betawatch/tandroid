// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d13 implements nu4, sz7 {
    public final /* synthetic */ i13 a;

    public /* synthetic */ d13(i13 i13Var) {
        this.a = i13Var;
    }

    @Override // nu4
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

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        WindowInsets g = eddVar.g();
        i13 i13Var = this.a;
        i13Var.m0(g);
        i13Var.P1.a(eddVar.a.f(8).d > 0, true);
        return edd.b;
    }
}
