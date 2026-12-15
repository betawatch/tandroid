// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qk3 implements gj5, vf9 {
    public final /* synthetic */ om3 a;

    public /* synthetic */ qk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override // gj5
    public final void a(hj5 hj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(zl7.a(-j, 0L));
        om3 om3Var = this.a;
        im3 im3Var = om3Var.E2;
        if (om3Var.D2) {
            om3Var.removeSelfFromStack();
        }
        im3Var.r(om3Var, arrayList, null, true, om3Var.L2, om3Var.M2, om3Var.N2, null);
    }

    @Override // vf9
    public final void e() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // vf9
    public final boolean g(float f, float f2, int i, View view) {
        boolean z = view instanceof h49;
        om3 om3Var = this.a;
        if (z) {
            h49 h49Var = (h49) view;
            if (h49Var.o0) {
                om3Var.j5(h49Var.getDialogId(), view);
                return true;
            }
        }
        vl3 vl3Var = om3Var.D0;
        xc9 xc9Var = vl3Var.b0;
        return om3Var.E4(view, i, f, vl3Var.e0);
    }

    @Override // vf9
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
