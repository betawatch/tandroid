// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        vx5 vx5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd pdVar = ((kd) obj).d;
                pdVar.i(0, pdVar.f != null && pdVar.w.getScrollY() > pdVar.x.getTop());
                if (pdVar.u0 != null) {
                    if (pdVar.w.getHeight() + pdVar.w.getScrollY() < pdVar.x.getBottom()) {
                        z = true;
                    }
                }
                pdVar.i(1, z);
                pdVar.w.invalidate();
                break;
            case 1:
                ((oh4) obj).run();
                break;
            case 2:
                by5 by5Var = (by5) obj;
                if (by5Var.p0 != null && (vx5Var = by5Var.m) != null && vx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    by5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = by5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        by5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                dzc dzcVar = (dzc) obj;
                if (dzcVar.i1) {
                    dzcVar.h0();
                    break;
                }
                break;
            default:
                k1d k1dVar = (k1d) obj;
                PopupWindow popupWindow = k1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    k1dVar.c();
                    break;
                }
                break;
        }
    }
}
