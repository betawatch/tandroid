// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ le(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        z06 z06Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ze zeVar = ((me) obj).w;
                zeVar.j(0, zeVar.f != null && zeVar.w.getScrollY() > zeVar.x.getTop());
                if (zeVar.x0 != null) {
                    if (zeVar.w.getHeight() + zeVar.w.getScrollY() < zeVar.x.getBottom()) {
                        z = true;
                    }
                }
                zeVar.j(1, z);
                zeVar.w.invalidate();
                break;
            case 1:
                ((rj4) obj).run();
                break;
            case 2:
                g16 g16Var = (g16) obj;
                if (g16Var.x0 != null && (z06Var = g16Var.m) != null && z06Var.isShowing()) {
                    int[] iArr = new int[2];
                    g16Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = g16Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        g16Var.R();
                        break;
                    }
                }
                break;
            case 3:
                hqf hqfVar = (hqf) obj;
                if (hqfVar.l1) {
                    hqfVar.h0();
                    break;
                }
                break;
            default:
                psf psfVar = (psf) obj;
                PopupWindow popupWindow = psfVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    psfVar.c();
                    break;
                }
                break;
        }
    }
}
