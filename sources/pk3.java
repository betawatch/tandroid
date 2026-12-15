// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pk3 implements dj5, rf9 {
    public final /* synthetic */ nm3 a;

    public /* synthetic */ pk3(nm3 nm3Var) {
        this.a = nm3Var;
    }

    @Override // dj5
    public final void a(ej5 ej5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(vl7.a(-j, 0L));
        nm3 nm3Var = this.a;
        hm3 hm3Var = nm3Var.E2;
        if (nm3Var.D2) {
            nm3Var.removeSelfFromStack();
        }
        hm3Var.r(nm3Var, arrayList, null, true, nm3Var.L2, nm3Var.M2, nm3Var.N2, null);
    }

    @Override // rf9
    public final void e() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, View view) {
        boolean z = view instanceof d49;
        nm3 nm3Var = this.a;
        if (z) {
            d49 d49Var = (d49) view;
            if (d49Var.o0) {
                nm3Var.j5(d49Var.getDialogId(), view);
                return true;
            }
        }
        ul3 ul3Var = nm3Var.D0;
        tc9 tc9Var = ul3Var.b0;
        return nm3Var.E4(view, i, f, ul3Var.e0);
    }

    @Override // rf9
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
