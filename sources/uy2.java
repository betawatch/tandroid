// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy2 implements vz7, id9 {
    public final /* synthetic */ iz2 a;

    public /* synthetic */ uy2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        if (xd9Var != null) {
            iz2 iz2Var = this.a;
            z73 reactionsWindow = iz2Var.P.getReactionsWindow();
            boolean contains = iz2Var.o.contains(xd9Var.f);
            ArrayList arrayList = iz2Var.o;
            if (!contains) {
                arrayList.add(xd9Var.f);
                if (iz2Var.o.size() > 7) {
                    iz2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                iz2Var.o.remove(xd9Var.f);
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

    @Override // id9
    public final boolean n() {
        return true;
    }

    @Override // id9
    public final boolean o() {
        return false;
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        this.a.q = bm.I0(nddVar, false);
        return nddVar;
    }

    @Override // id9
    public final boolean y() {
        return false;
    }

    @Override // id9
    public final void u() {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
