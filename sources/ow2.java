// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow2 implements qu7, v79 {
    public final /* synthetic */ cx2 a;

    public /* synthetic */ ow2(cx2 cx2Var) {
        this.a = cx2Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        this.a.q = hl.I0(a7dVar, false);
        return a7dVar;
    }

    @Override // v79
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        if (k89Var != null) {
            cx2 cx2Var = this.a;
            p53 reactionsWindow = cx2Var.P.getReactionsWindow();
            boolean contains = cx2Var.o.contains(k89Var.f);
            ArrayList arrayList = cx2Var.o;
            if (!contains) {
                arrayList.add(k89Var.f);
                if (cx2Var.o.size() > 7) {
                    cx2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                cx2Var.o.remove(k89Var.f);
            }
            cx2Var.P.setSelectedEmojis(cx2Var.o);
            if (reactionsWindow != null) {
                l53 l53Var = reactionsWindow.m;
                cx2Var.P.m(null, null, false);
                if (l53Var != null) {
                    l53Var.setSelectedReactions(cx2Var.o);
                    l53Var.setRecentReactions(cx2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // v79
    public final boolean b() {
        return true;
    }

    @Override // v79
    public final boolean c() {
        return false;
    }

    @Override // v79
    public final boolean q() {
        return false;
    }

    @Override // v79
    public final void n() {
    }

    @Override // v79
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
