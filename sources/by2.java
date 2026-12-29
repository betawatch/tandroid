// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class by2 implements t18, me9 {
    public final /* synthetic */ oy2 a;

    public /* synthetic */ by2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override // me9
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        if (af9Var != null) {
            oy2 oy2Var = this.a;
            c73 reactionsWindow = oy2Var.P.getReactionsWindow();
            boolean contains = oy2Var.o.contains(af9Var.f);
            ArrayList arrayList = oy2Var.o;
            if (!contains) {
                arrayList.add(af9Var.f);
                if (oy2Var.o.size() > 7) {
                    oy2Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                oy2Var.o.remove(af9Var.f);
            }
            oy2Var.P.setSelectedEmojis(oy2Var.o);
            if (reactionsWindow != null) {
                y63 y63Var = reactionsWindow.m;
                oy2Var.P.m(null, null, false);
                if (y63Var != null) {
                    y63Var.setSelectedReactions(oy2Var.o);
                    y63Var.setRecentReactions(oy2Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // me9
    public final boolean J() {
        return true;
    }

    @Override // me9
    public final boolean L() {
        return false;
    }

    @Override // me9
    public final boolean n0() {
        return false;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        this.a.q = nm.J0(b4gVar, false);
        return b4gVar;
    }

    @Override // me9
    public final void b0() {
    }

    @Override // me9
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
