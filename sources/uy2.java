// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy2 implements sz7, fd9 {
    public final /* synthetic */ iz2 a;

    public /* synthetic */ uy2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        if (ud9Var != null) {
            iz2 iz2Var = this.a;
            z73 reactionsWindow = iz2Var.P.getReactionsWindow();
            boolean contains = iz2Var.o.contains(ud9Var.f);
            ArrayList arrayList = iz2Var.o;
            if (!contains) {
                arrayList.add(ud9Var.f);
                if (iz2Var.o.size() > 7) {
                    iz2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                iz2Var.o.remove(ud9Var.f);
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

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        return false;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        this.a.q = bm.I0(eddVar, false);
        return eddVar;
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }

    @Override // fd9
    public final void v() {
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
