// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        l06 l06Var;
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
                ((oj4) obj).run();
                break;
            case 2:
                s06 s06Var = (s06) obj;
                if (s06Var.x0 != null && (l06Var = s06Var.m) != null && l06Var.isShowing()) {
                    int[] iArr = new int[2];
                    s06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = s06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        s06Var.R();
                        break;
                    }
                }
                break;
            case 3:
                n3d n3dVar = (n3d) obj;
                if (n3dVar.i1) {
                    n3dVar.h0();
                    break;
                }
                break;
            default:
                w5d w5dVar = (w5d) obj;
                PopupWindow popupWindow = w5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    w5dVar.c();
                    break;
                }
                break;
        }
    }
}
