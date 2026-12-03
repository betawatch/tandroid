// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements kw7, p99 {
    public final /* synthetic */ oy2 a;

    public /* synthetic */ ay2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        if (ea9Var != null) {
            oy2 oy2Var = this.a;
            d73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(ea9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (!contains) {
                arrayList.add(ea9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                oy2Var.o.remove(ea9Var.f);
            }
            oy2Var.P.setSelectedEmojis(oy2Var.o);
            if (reactionsWindow != null) {
                z63 z63Var = reactionsWindow.m;
                oy2Var.P.m(null, null, false);
                if (z63Var != null) {
                    z63Var.setSelectedReactions(oy2Var.o);
                    z63Var.setRecentReactions(oy2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        this.a.q = ol.I0(d9dVar, false);
        return d9dVar;
    }

    @Override // p99
    public final boolean u() {
        return false;
    }

    @Override // p99
    public final void r() {
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
