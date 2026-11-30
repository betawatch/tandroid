// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hi3 implements ye5, ia9 {
    public final /* synthetic */ gk3 a;

    public /* synthetic */ hi3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    @Override // ye5
    public final void a(ze5 ze5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(th7.a(-j, 0L));
        gk3 gk3Var = this.a;
        ak3 ak3Var = gk3Var.E2;
        if (gk3Var.D2) {
            gk3Var.removeSelfFromStack();
        }
        ak3Var.q(gk3Var, arrayList, null, true, gk3Var.L2, gk3Var.M2, gk3Var.N2, null);
    }

    @Override // ia9
    public final void g() {
        Point point = hl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        boolean z = view instanceof qy8;
        gk3 gk3Var = this.a;
        if (z) {
            qy8 qy8Var = (qy8) view;
            if (qy8Var.p0) {
                gk3Var.h5(qy8Var.getDialogId(), view);
                return true;
            }
        }
        mj3 mj3Var = gk3Var.D0;
        yz9 yz9Var = mj3Var.b0;
        return gk3Var.C4(view, i, f, mj3Var.e0);
    }

    @Override // ia9
    public final void i(float f) {
        Point point = hl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
