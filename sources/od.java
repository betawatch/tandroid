// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        pz5 pz5Var;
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
                ((ii4) obj).run();
                break;
            case 2:
                wz5 wz5Var = (wz5) obj;
                if (wz5Var.x0 != null && (pz5Var = wz5Var.m) != null && pz5Var.isShowing()) {
                    int[] iArr = new int[2];
                    wz5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = wz5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        wz5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                t1d t1dVar = (t1d) obj;
                if (t1dVar.i1) {
                    t1dVar.h0();
                    break;
                }
                break;
            default:
                d4d d4dVar = (d4d) obj;
                PopupWindow popupWindow = d4dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    d4dVar.c();
                    break;
                }
                break;
        }
    }
}
