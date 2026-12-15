// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        j06 j06Var;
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
                ((mj4) obj).run();
                break;
            case 2:
                q06 q06Var = (q06) obj;
                if (q06Var.x0 != null && (j06Var = q06Var.m) != null && j06Var.isShowing()) {
                    int[] iArr = new int[2];
                    q06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = q06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        q06Var.R();
                        break;
                    }
                }
                break;
            case 3:
                e3d e3dVar = (e3d) obj;
                if (e3dVar.i1) {
                    e3dVar.h0();
                    break;
                }
                break;
            default:
                m5d m5dVar = (m5d) obj;
                PopupWindow popupWindow = m5dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    m5dVar.c();
                    break;
                }
                break;
        }
    }
}
