// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx2 implements st7, w69 {
    public final /* synthetic */ xx2 a;

    public /* synthetic */ jx2(xx2 xx2Var) {
        this.a = xx2Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        this.a.q = hm.H0(t5dVar, false);
        return t5dVar;
    }

    @Override // w69
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        if (l79Var != null) {
            xx2 xx2Var = this.a;
            l63 reactionsWindow = xx2Var.P.getReactionsWindow();
            boolean contains = xx2Var.o.contains(l79Var.f);
            ArrayList arrayList = xx2Var.o;
            if (!contains) {
                arrayList.add(l79Var.f);
                if (xx2Var.o.size() > 7) {
                    xx2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                xx2Var.o.remove(l79Var.f);
            }
            xx2Var.P.setSelectedEmojis(xx2Var.o);
            if (reactionsWindow != null) {
                h63 h63Var = reactionsWindow.m;
                xx2Var.P.m(null, null, false);
                if (h63Var != null) {
                    h63Var.setSelectedReactions(xx2Var.o);
                    h63Var.setRecentReactions(xx2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        return false;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // w69
    public final void m() {
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
