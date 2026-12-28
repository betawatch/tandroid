// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gm3 implements l5a, hv4 {
    public final /* synthetic */ zm3 a;

    public /* synthetic */ gm3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override // l5a
    public final void B(xi3 xi3Var) {
        this.a.k5(xi3Var);
    }

    public final void a(km4 km4Var) {
        zm3 zm3Var = this.a;
        if (zm3Var.v3) {
            hm3 hm3Var = zm3Var.G0;
            if (hm3Var != null) {
                hm3Var.G0.remove(km4Var);
                hm3 hm3Var2 = zm3Var.G0;
                String obj = zm3Var.n0.getSearchField().getText().toString();
                View currentView = hm3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(hm3Var2.Q0) ? true : !hm3Var2.k0;
                hm3Var2.Q0 = obj;
                hm3Var2.P(currentView, hm3Var2.getCurrentPosition(), obj, z);
            }
            zm3Var.B5(true, null, null, false, true);
            zm3Var.c0.a.l(zm3Var.b0.r);
        }
    }

    @Override // l5a
    public final void e(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // l5a
    public final void finish() {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }
}
