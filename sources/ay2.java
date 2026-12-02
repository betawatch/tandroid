// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements lw7, q99 {
    public final /* synthetic */ oy2 a;

    public /* synthetic */ ay2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override // q99
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        if (fa9Var != null) {
            oy2 oy2Var = this.a;
            d73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(fa9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (!contains) {
                arrayList.add(fa9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                oy2Var.o.remove(fa9Var.f);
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

    @Override // q99
    public final boolean l() {
        return true;
    }

    @Override // q99
    public final boolean m() {
        return false;
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        this.a.q = ol.I0(e9dVar, false);
        return e9dVar;
    }

    @Override // q99
    public final boolean u() {
        return false;
    }

    @Override // q99
    public final void r() {
    }

    @Override // q99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
