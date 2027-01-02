// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov2 implements vu7, n59 {
    public final /* synthetic */ aw2 a;

    public /* synthetic */ ov2(aw2 aw2Var) {
        this.a = aw2Var;
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        if (a69Var != null) {
            aw2 aw2Var = this.a;
            j43 reactionsWindow = aw2Var.P.getReactionsWindow();
            boolean contains = aw2Var.o.contains(a69Var.f);
            ArrayList arrayList = aw2Var.o;
            if (!contains) {
                arrayList.add(a69Var.f);
                if (aw2Var.o.size() > 7) {
                    aw2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                aw2Var.o.remove(a69Var.f);
            }
            aw2Var.P.setSelectedEmojis(aw2Var.o);
            if (reactionsWindow != null) {
                wh1 wh1Var = reactionsWindow.m;
                aw2Var.P.m(null, null, false);
                if (wh1Var != null) {
                    wh1Var.setSelectedReactions(aw2Var.o);
                    wh1Var.setRecentReactions(aw2Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        this.a.q = pm.J0(mbgVar, false);
        return mbgVar;
    }

    @Override // n59
    public final void D0() {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
