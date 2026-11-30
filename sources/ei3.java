// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ei3 implements ud5, c99 {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ ei3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // ud5
    public final void a(vd5 vd5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(qg7.a(-j, 0L));
        dk3 dk3Var = this.a;
        xj3 xj3Var = dk3Var.E2;
        if (dk3Var.D2) {
            dk3Var.removeSelfFromStack();
        }
        xj3Var.q(dk3Var, arrayList, null, true, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        boolean z = view instanceof hx8;
        dk3 dk3Var = this.a;
        if (z) {
            hx8 hx8Var = (hx8) view;
            if (hx8Var.p0) {
                dk3Var.h5(hx8Var.getDialogId(), view);
                return true;
            }
        }
        kj3 kj3Var = dk3Var.D0;
        ry9 ry9Var = kj3Var.b0;
        return dk3Var.C4(view, i, f, kj3Var.e0);
    }

    @Override // c99
    public final void f() {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // c99
    public final void h(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
