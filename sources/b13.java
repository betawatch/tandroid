// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b13 implements x78, am9 {
    public final /* synthetic */ p13 a;

    public /* synthetic */ b13(p13 p13Var) {
        this.a = p13Var;
    }

    @Override // am9
    public final boolean A() {
        return false;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        this.a.q = cn.J0(rqdVar, false);
        return rqdVar;
    }

    @Override // am9
    public final boolean Q() {
        return false;
    }

    @Override // am9
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        if (pm9Var != null) {
            p13 p13Var = this.a;
            ga3 reactionsWindow = p13Var.P.getReactionsWindow();
            boolean contains = p13Var.o.contains(pm9Var.f);
            ArrayList arrayList = p13Var.o;
            if (!contains) {
                arrayList.add(pm9Var.f);
                if (p13Var.o.size() > 7) {
                    p13Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                p13Var.o.remove(pm9Var.f);
            }
            p13Var.P.setSelectedEmojis(p13Var.o);
            if (reactionsWindow != null) {
                ca3 ca3Var = reactionsWindow.m;
                p13Var.P.m(null, null, false);
                if (ca3Var != null) {
                    ca3Var.setSelectedReactions(p13Var.o);
                    ca3Var.setRecentReactions(p13Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // am9
    public final boolean z() {
        return true;
    }

    @Override // am9
    public final void M() {
    }

    @Override // am9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
