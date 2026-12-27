// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ao3 implements xo5, gn9 {
    public final /* synthetic */ yp3 a;

    public /* synthetic */ ao3(yp3 yp3Var) {
        this.a = yp3Var;
    }

    @Override // xo5
    public final void a(yo5 yo5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ls7.a(-j, 0L));
        yp3 yp3Var = this.a;
        sp3 sp3Var = yp3Var.H2;
        if (yp3Var.G2) {
            yp3Var.removeSelfFromStack();
        }
        sp3Var.s(yp3Var, arrayList, null, true, yp3Var.O2, yp3Var.P2, yp3Var.Q2, null);
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        boolean z = view instanceof qb9;
        yp3 yp3Var = this.a;
        if (z) {
            qb9 qb9Var = (qb9) view;
            if (qb9Var.r0) {
                yp3Var.q5(qb9Var.getDialogId(), view);
                return true;
            }
        }
        fp3 fp3Var = yp3Var.G0;
        uca ucaVar = fp3Var.e0;
        return yp3Var.L4(view, i, f, fp3Var.h0);
    }

    @Override // gn9
    public final void g() {
        Point point = an.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // gn9
    public final void j(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
