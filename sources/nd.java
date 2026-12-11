// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        nz5 nz5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ce ceVar = ((od) obj).w;
                ceVar.j(0, ceVar.f != null && ceVar.w.getScrollY() > ceVar.x.getTop());
                if (ceVar.u0 != null) {
                    if (ceVar.w.getHeight() + ceVar.w.getScrollY() < ceVar.x.getBottom()) {
                        z = true;
                    }
                }
                ceVar.j(1, z);
                ceVar.w.invalidate();
                break;
            case 1:
                ((qi4) obj).run();
                break;
            case 2:
                uz5 uz5Var = (uz5) obj;
                if (uz5Var.x0 != null && (nz5Var = uz5Var.m) != null && nz5Var.isShowing()) {
                    int[] iArr = new int[2];
                    uz5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = uz5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        uz5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                k1d k1dVar = (k1d) obj;
                if (k1dVar.i1) {
                    k1dVar.h0();
                    break;
                }
                break;
            default:
                t3d t3dVar = (t3d) obj;
                PopupWindow popupWindow = t3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    t3dVar.c();
                    break;
                }
                break;
        }
    }
}
