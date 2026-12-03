// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by2 implements lw7, r99 {
    public final /* synthetic */ py2 a;

    public /* synthetic */ by2(py2 py2Var) {
        this.a = py2Var;
    }

    @Override // r99
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        if (ga9Var != null) {
            py2 py2Var = this.a;
            e73 reactionsWindow = py2Var.P.getReactionsWindow();
            boolean contains = py2Var.o.contains(ga9Var.f);
            ArrayList arrayList = py2Var.o;
            if (!contains) {
                arrayList.add(ga9Var.f);
                if (py2Var.o.size() > 7) {
                    py2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                py2Var.o.remove(ga9Var.f);
            }
            py2Var.P.setSelectedEmojis(py2Var.o);
            if (reactionsWindow != null) {
                a73 a73Var = reactionsWindow.m;
                py2Var.P.m(null, null, false);
                if (a73Var != null) {
                    a73Var.setSelectedReactions(py2Var.o);
                    a73Var.setRecentReactions(py2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // r99
    public final boolean l() {
        return true;
    }

    @Override // r99
    public final boolean m() {
        return false;
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        this.a.q = pl.I0(d9dVar, false);
        return d9dVar;
    }

    @Override // r99
    public final boolean u() {
        return false;
    }

    @Override // r99
    public final void r() {
    }

    @Override // r99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
