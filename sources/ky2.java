// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky2 implements gz7, mc9 {
    public final /* synthetic */ yy2 a;

    public /* synthetic */ ky2(yy2 yy2Var) {
        this.a = yy2Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        this.a.q = bm.I0(sbdVar, false);
        return sbdVar;
    }

    @Override // mc9
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        if (bd9Var != null) {
            yy2 yy2Var = this.a;
            n73 reactionsWindow = yy2Var.P.getReactionsWindow();
            boolean contains = yy2Var.o.contains(bd9Var.f);
            ArrayList arrayList = yy2Var.o;
            if (!contains) {
                arrayList.add(bd9Var.f);
                if (yy2Var.o.size() > 7) {
                    yy2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                yy2Var.o.remove(bd9Var.f);
            }
            yy2Var.P.setSelectedEmojis(yy2Var.o);
            if (reactionsWindow != null) {
                j73 j73Var = reactionsWindow.m;
                yy2Var.P.m(null, null, false);
                if (j73Var != null) {
                    j73Var.setSelectedReactions(yy2Var.o);
                    j73Var.setRecentReactions(yy2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // mc9
    public final boolean n() {
        return true;
    }

    @Override // mc9
    public final boolean o() {
        return false;
    }

    @Override // mc9
    public final boolean t() {
        return false;
    }

    @Override // mc9
    public final void s() {
    }

    @Override // mc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
