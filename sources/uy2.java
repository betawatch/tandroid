// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy2 implements yz7, ld9 {
    public final /* synthetic */ iz2 a;

    public /* synthetic */ uy2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // ld9
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        if (ae9Var != null) {
            iz2 iz2Var = this.a;
            z73 reactionsWindow = iz2Var.P.getReactionsWindow();
            boolean contains = iz2Var.o.contains(ae9Var.f);
            ArrayList arrayList = iz2Var.o;
            if (!contains) {
                arrayList.add(ae9Var.f);
                if (iz2Var.o.size() > 7) {
                    iz2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                iz2Var.o.remove(ae9Var.f);
            }
            iz2Var.P.setSelectedEmojis(iz2Var.o);
            if (reactionsWindow != null) {
                v73 v73Var = reactionsWindow.m;
                iz2Var.P.m(null, null, false);
                if (v73Var != null) {
                    v73Var.setSelectedReactions(iz2Var.o);
                    v73Var.setRecentReactions(iz2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // ld9
    public final boolean n() {
        return true;
    }

    @Override // ld9
    public final boolean o() {
        return false;
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        this.a.q = bm.I0(rddVar, false);
        return rddVar;
    }

    @Override // ld9
    public final boolean y() {
        return false;
    }

    @Override // ld9
    public final void u() {
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
