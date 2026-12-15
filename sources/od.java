// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        m06 m06Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                de deVar = ((pd) obj).w;
                deVar.j(0, deVar.f != null && deVar.w.getScrollY() > deVar.x.getTop());
                if (deVar.u0 != null) {
                    if (deVar.w.getHeight() + deVar.w.getScrollY() < deVar.x.getBottom()) {
                        z = true;
                    }
                }
                deVar.j(1, z);
                deVar.w.invalidate();
                break;
            case 1:
                ((pj4) obj).run();
                break;
            case 2:
                t06 t06Var = (t06) obj;
                if (t06Var.x0 != null && (m06Var = t06Var.m) != null && m06Var.isShowing()) {
                    int[] iArr = new int[2];
                    t06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = t06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        t06Var.R();
                        break;
                    }
                }
                break;
            case 3:
                p3d p3dVar = (p3d) obj;
                if (p3dVar.i1) {
                    p3dVar.h0();
                    break;
                }
                break;
            default:
                y5d y5dVar = (y5d) obj;
                PopupWindow popupWindow = y5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    y5dVar.c();
                    break;
                }
                break;
        }
    }
}
