// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class cs9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new cs9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // yhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ds9 ds9Var = (ds9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        zq9 zq9Var = (zq9) zhcVar.I;
        ArrayList arrayList = ds9Var.E;
        ds9Var.a = wl0Var;
        ds9Var.O = zq9Var;
        ds9Var.c(wl0Var);
        if (wl0Var != null) {
            wl0 wl0Var2 = ds9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (wl0Var.g == null) {
                wl0Var.g = new r67();
            }
        }
        ds9Var.p();
        ds9Var.w.b();
        if (ds9Var.a0 >= arrayList.size()) {
            ds9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        ds9Var.b0 = 0.0f;
        ds9Var.V.e(true, ds9Var.n() ? 1.0f : 0.0f);
        ds9Var.q(false);
        ds9Var.requestLayout();
        ds9Var.invalidate();
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        ds9 ds9Var = new ds9(context, rxbVar);
        ds9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return ds9Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
