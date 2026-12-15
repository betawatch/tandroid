// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qk3 implements fj5, uf9 {
    public final /* synthetic */ om3 a;

    public /* synthetic */ qk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override // fj5
    public final void a(gj5 gj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(yl7.a(-j, 0L));
        om3 om3Var = this.a;
        im3 im3Var = om3Var.E2;
        if (om3Var.D2) {
            om3Var.removeSelfFromStack();
        }
        im3Var.r(om3Var, arrayList, null, true, om3Var.L2, om3Var.M2, om3Var.N2, null);
    }

    @Override // uf9
    public final void e() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // uf9
    public final boolean g(float f, float f2, int i, View view) {
        boolean z = view instanceof g49;
        om3 om3Var = this.a;
        if (z) {
            g49 g49Var = (g49) view;
            if (g49Var.o0) {
                om3Var.j5(g49Var.getDialogId(), view);
                return true;
            }
        }
        vl3 vl3Var = om3Var.D0;
        wc9 wc9Var = vl3Var.b0;
        return om3Var.E4(view, i, f, vl3Var.e0);
    }

    @Override // uf9
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
