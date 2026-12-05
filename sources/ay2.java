// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements ux7, ya9 {
    public final /* synthetic */ oy2 a;

    public /* synthetic */ ay2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        this.a.q = pl.I0(tadVar, false);
        return tadVar;
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        if (nb9Var != null) {
            oy2 oy2Var = this.a;
            d73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(nb9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (!contains) {
                arrayList.add(nb9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                oy2Var.o.remove(nb9Var.f);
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

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // ya9
    public final void s() {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
