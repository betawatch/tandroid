// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        r56 r56Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ee eeVar = ((qd) obj).w;
                eeVar.j(0, eeVar.f != null && eeVar.w.getScrollY() > eeVar.x.getTop());
                if (eeVar.x0 != null) {
                    if (eeVar.w.getHeight() + eeVar.w.getScrollY() < eeVar.x.getBottom()) {
                        z = true;
                    }
                }
                eeVar.j(1, z);
                eeVar.w.invalidate();
                break;
            case 1:
                ((dn4) obj).run();
                break;
            case 2:
                y56 y56Var = (y56) obj;
                if (y56Var.x0 != null && (r56Var = y56Var.m) != null && r56Var.isShowing()) {
                    int[] iArr = new int[2];
                    y56Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = y56Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        y56Var.R();
                        break;
                    }
                }
                break;
            case 3:
                zdd zddVar = (zdd) obj;
                if (zddVar.l1) {
                    zddVar.h0();
                    break;
                }
                break;
            default:
                igd igdVar = (igd) obj;
                PopupWindow popupWindow = igdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    igdVar.c();
                    break;
                }
                break;
        }
    }
}
