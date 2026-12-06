// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy2 implements by7, hb9 {
    public final /* synthetic */ ty2 a;

    public /* synthetic */ fy2(ty2 ty2Var) {
        this.a = ty2Var;
    }

    @Override // hb9
    public final boolean E() {
        return false;
    }

    @Override // hb9
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        if (wb9Var != null) {
            ty2 ty2Var = this.a;
            h73 reactionsWindow = ty2Var.P.getReactionsWindow();
            boolean contains = ty2Var.o.contains(wb9Var.f);
            ArrayList arrayList = ty2Var.o;
            if (!contains) {
                arrayList.add(wb9Var.f);
                if (ty2Var.o.size() > 7) {
                    ty2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                ty2Var.o.remove(wb9Var.f);
            }
            ty2Var.P.setSelectedEmojis(ty2Var.o);
            if (reactionsWindow != null) {
                d73 d73Var = reactionsWindow.m;
                ty2Var.P.m(null, null, false);
                if (d73Var != null) {
                    d73Var.setSelectedReactions(ty2Var.o);
                    d73Var.setRecentReactions(ty2Var.P.W);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // hb9
    public final boolean r() {
        return true;
    }

    @Override // hb9
    public final boolean s() {
        return false;
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        this.a.q = ul.I0(zadVar, false);
        return zadVar;
    }

    @Override // hb9
    public final void z() {
    }

    @Override // hb9
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
