// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class tl9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new tl9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // sac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ul9 ul9Var = (ul9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        qk9 qk9Var = (qk9) tacVar.I;
        ArrayList arrayList = ul9Var.E;
        ul9Var.a = mk0Var;
        ul9Var.O = qk9Var;
        ul9Var.c(mk0Var);
        if (mk0Var != null) {
            mk0 mk0Var2 = ul9Var.a;
            if (mk0Var2 != null) {
                TL_iv.PageBlock pageBlock = mk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (mk0Var.g == null) {
                mk0Var.g = new t17();
            }
        }
        ul9Var.p();
        ul9Var.w.b();
        if (ul9Var.a0 >= arrayList.size()) {
            ul9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        ul9Var.b0 = 0.0f;
        ul9Var.V.e(true, ul9Var.n() ? 1.0f : 0.0f);
        ul9Var.q(false);
        ul9Var.requestLayout();
        ul9Var.invalidate();
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ul9 ul9Var = new ul9(context, kqbVar);
        ul9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return ul9Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
