// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        av5 av5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                hd hdVar = ((cd) obj).d;
                hdVar.i(0, hdVar.f != null && hdVar.w.getScrollY() > hdVar.x.getTop());
                if (hdVar.u0 != null) {
                    if (hdVar.w.getHeight() + hdVar.w.getScrollY() < hdVar.x.getBottom()) {
                        z = true;
                    }
                }
                hdVar.i(1, z);
                hdVar.w.invalidate();
                break;
            case 1:
                ((of4) obj).run();
                break;
            case 2:
                gv5 gv5Var = (gv5) obj;
                if (gv5Var.p0 != null && (av5Var = gv5Var.m) != null && av5Var.isShowing()) {
                    int[] iArr = new int[2];
                    gv5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = gv5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        gv5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                tvc tvcVar = (tvc) obj;
                if (tvcVar.i1) {
                    tvcVar.h0();
                    break;
                }
                break;
            default:
                uxc uxcVar = (uxc) obj;
                PopupWindow popupWindow = uxcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    uxcVar.c();
                    break;
                }
                break;
        }
    }
}
