// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx2 implements uv7, x89 {
    public final /* synthetic */ vx2 a;

    public /* synthetic */ hx2(vx2 vx2Var) {
        this.a = vx2Var;
    }

    @Override // x89
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        if (m99Var != null) {
            vx2 vx2Var = this.a;
            k63 reactionsWindow = vx2Var.P.getReactionsWindow();
            boolean contains = vx2Var.o.contains(m99Var.f);
            ArrayList arrayList = vx2Var.o;
            if (!contains) {
                arrayList.add(m99Var.f);
                if (vx2Var.o.size() > 7) {
                    vx2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                vx2Var.o.remove(m99Var.f);
            }
            vx2Var.P.setSelectedEmojis(vx2Var.o);
            if (reactionsWindow != null) {
                g63 g63Var = reactionsWindow.m;
                vx2Var.P.m(null, null, false);
                if (g63Var != null) {
                    g63Var.setSelectedReactions(vx2Var.o);
                    g63Var.setRecentReactions(vx2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // x89
    public final boolean k() {
        return true;
    }

    @Override // x89
    public final boolean l() {
        return false;
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        this.a.q = gl.I0(e8dVar, false);
        return e8dVar;
    }

    @Override // x89
    public final boolean t() {
        return false;
    }

    @Override // x89
    public final void r() {
    }

    @Override // x89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
