// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry2 implements l18, gf9 {
    public final /* synthetic */ fz2 a;

    public /* synthetic */ ry2(fz2 fz2Var) {
        this.a = fz2Var;
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        this.a.q = bm.J0(bhdVar, false);
        return bhdVar;
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        if (vf9Var != null) {
            fz2 fz2Var = this.a;
            u73 reactionsWindow = fz2Var.P.getReactionsWindow();
            boolean contains = fz2Var.o.contains(vf9Var.f);
            ArrayList arrayList = fz2Var.o;
            if (!contains) {
                arrayList.add(vf9Var.f);
                if (fz2Var.o.size() > 7) {
                    fz2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                fz2Var.o.remove(vf9Var.f);
            }
            fz2Var.P.setSelectedEmojis(fz2Var.o);
            if (reactionsWindow != null) {
                q73 q73Var = reactionsWindow.m;
                fz2Var.P.m(null, null, false);
                if (q73Var != null) {
                    q73Var.setSelectedReactions(fz2Var.o);
                    q73Var.setRecentReactions(fz2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // gf9
    public final boolean p() {
        return false;
    }

    @Override // gf9
    public final void y() {
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
