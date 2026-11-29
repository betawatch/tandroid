// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dm9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new dm9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // dbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        em9 em9Var = (em9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        al9 al9Var = (al9) ebcVar.I;
        ArrayList arrayList = em9Var.E;
        em9Var.a = ml0Var;
        em9Var.O = al9Var;
        em9Var.c(ml0Var);
        if (ml0Var != null) {
            ml0 ml0Var2 = em9Var.a;
            if (ml0Var2 != null) {
                TL_iv.PageBlock pageBlock = ml0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (ml0Var.g == null) {
                ml0Var.g = new n27();
            }
        }
        em9Var.p();
        em9Var.w.b();
        if (em9Var.a0 >= arrayList.size()) {
            em9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        em9Var.b0 = 0.0f;
        em9Var.V.e(true, em9Var.n() ? 1.0f : 0.0f);
        em9Var.q(false);
        em9Var.requestLayout();
        em9Var.invalidate();
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        em9 em9Var = new em9(context, wqbVar);
        em9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return em9Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
