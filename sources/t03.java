// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t03 implements s78, ul9 {
    public final /* synthetic */ h13 a;

    public /* synthetic */ t03(h13 h13Var) {
        this.a = h13Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        this.a.q = an.J0(w9fVar, false);
        return w9fVar;
    }

    @Override // ul9
    public final boolean F0() {
        return false;
    }

    @Override // ul9
    public final boolean S() {
        return false;
    }

    @Override // ul9
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        if (jm9Var != null) {
            h13 h13Var = this.a;
            x93 reactionsWindow = h13Var.P.getReactionsWindow();
            boolean contains = h13Var.o.contains(jm9Var.f);
            ArrayList arrayList = h13Var.o;
            if (!contains) {
                arrayList.add(jm9Var.f);
                if (h13Var.o.size() > 7) {
                    h13Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                h13Var.o.remove(jm9Var.f);
            }
            h13Var.P.setSelectedEmojis(h13Var.o);
            if (reactionsWindow != null) {
                t93 t93Var = reactionsWindow.m;
                h13Var.P.m(null, null, false);
                if (t93Var != null) {
                    t93Var.setSelectedReactions(h13Var.o);
                    t93Var.setRecentReactions(h13Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // ul9
    public final boolean v() {
        return true;
    }

    @Override // ul9
    public final void x0() {
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
