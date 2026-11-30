// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw2 implements it7, p69 {
    public final /* synthetic */ ax2 a;

    public /* synthetic */ mw2(ax2 ax2Var) {
        this.a = ax2Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        this.a.q = gl.I0(i5dVar, false);
        return i5dVar;
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        if (e79Var != null) {
            ax2 ax2Var = this.a;
            n53 reactionsWindow = ax2Var.P.getReactionsWindow();
            boolean contains = ax2Var.o.contains(e79Var.f);
            ArrayList arrayList = ax2Var.o;
            if (!contains) {
                arrayList.add(e79Var.f);
                if (ax2Var.o.size() > 7) {
                    ax2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                ax2Var.o.remove(e79Var.f);
            }
            ax2Var.P.setSelectedEmojis(ax2Var.o);
            if (reactionsWindow != null) {
                j53 j53Var = reactionsWindow.m;
                ax2Var.P.m(null, null, false);
                if (j53Var != null) {
                    j53Var.setSelectedReactions(ax2Var.o);
                    j53Var.setRecentReactions(ax2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    @Override // p69
    public final void k() {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
