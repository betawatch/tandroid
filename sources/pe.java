// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        z66 z66Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ef efVar = ((qe) obj).w;
                efVar.j(0, efVar.f != null && efVar.w.getScrollY() > efVar.x.getTop());
                if (efVar.x0 != null) {
                    if (efVar.w.getHeight() + efVar.w.getScrollY() < efVar.x.getBottom()) {
                        z = true;
                    }
                }
                efVar.j(1, z);
                efVar.w.invalidate();
                break;
            case 1:
                ((qn4) obj).run();
                break;
            case 2:
                g76 g76Var = (g76) obj;
                if (g76Var.x0 != null && (z66Var = g76Var.m) != null && z66Var.isShowing()) {
                    int[] iArr = new int[2];
                    g76Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = g76Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        g76Var.R();
                        break;
                    }
                }
                break;
            case 3:
                mgd mgdVar = (mgd) obj;
                if (mgdVar.l1) {
                    mgdVar.h0();
                    break;
                }
                break;
            default:
                wid widVar = (wid) obj;
                PopupWindow popupWindow = widVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    widVar.c();
                    break;
                }
                break;
        }
    }
}
