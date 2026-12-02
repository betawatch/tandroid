// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx2 implements vv7, z89 {
    public final /* synthetic */ vx2 a;

    public /* synthetic */ hx2(vx2 vx2Var) {
        this.a = vx2Var;
    }

    @Override // z89
    public final void j(View view, o99 o99Var, boolean z, boolean z2) {
        if (o99Var != null) {
            vx2 vx2Var = this.a;
            k63 reactionsWindow = vx2Var.P.getReactionsWindow();
            boolean contains = vx2Var.o.contains(o99Var.f);
            ArrayList arrayList = vx2Var.o;
            if (!contains) {
                arrayList.add(o99Var.f);
                if (vx2Var.o.size() > 7) {
                    vx2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                vx2Var.o.remove(o99Var.f);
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

    @Override // z89
    public final boolean k() {
        return true;
    }

    @Override // z89
    public final boolean l() {
        return false;
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        this.a.q = gl.I0(f8dVar, false);
        return f8dVar;
    }

    @Override // z89
    public final boolean t() {
        return false;
    }

    @Override // z89
    public final void r() {
    }

    @Override // z89
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
