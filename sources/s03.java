// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s03 implements v68, vk9 {
    public final /* synthetic */ g13 a;

    public /* synthetic */ s03(g13 g13Var) {
        this.a = g13Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        this.a.q = an.J0(h8fVar, false);
        return h8fVar;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        if (kl9Var != null) {
            g13 g13Var = this.a;
            w93 reactionsWindow = g13Var.P.getReactionsWindow();
            boolean contains = g13Var.o.contains(kl9Var.f);
            ArrayList arrayList = g13Var.o;
            if (!contains) {
                arrayList.add(kl9Var.f);
                if (g13Var.o.size() > 7) {
                    g13Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                g13Var.o.remove(kl9Var.f);
            }
            g13Var.P.setSelectedEmojis(g13Var.o);
            if (reactionsWindow != null) {
                s93 s93Var = reactionsWindow.m;
                g13Var.P.m(null, null, false);
                if (s93Var != null) {
                    s93Var.setSelectedReactions(g13Var.o);
                    s93Var.setRecentReactions(g13Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
