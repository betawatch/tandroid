// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class an9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new an9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // zbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        bn9 bn9Var = (bn9) view;
        mk0 mk0Var = (mk0) accVar.H;
        xl9 xl9Var = (xl9) accVar.I;
        ArrayList arrayList = bn9Var.E;
        bn9Var.a = mk0Var;
        bn9Var.O = xl9Var;
        bn9Var.c(mk0Var);
        if (mk0Var != null) {
            mk0 mk0Var2 = bn9Var.a;
            if (mk0Var2 != null) {
                TL_iv.PageBlock pageBlock = mk0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (mk0Var.g == null) {
                mk0Var.g = new v27();
            }
        }
        bn9Var.p();
        bn9Var.w.b();
        if (bn9Var.a0 >= arrayList.size()) {
            bn9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        bn9Var.b0 = 0.0f;
        bn9Var.V.e(true, bn9Var.n() ? 1.0f : 0.0f);
        bn9Var.q(false);
        bn9Var.requestLayout();
        bn9Var.invalidate();
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        bn9 bn9Var = new bn9(context, trbVar);
        bn9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return bn9Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
