// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ce(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        vv5 vv5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ie ieVar = ((de) obj).d;
                ieVar.i(0, ieVar.f != null && ieVar.w.getScrollY() > ieVar.x.getTop());
                if (ieVar.u0 != null) {
                    if (ieVar.w.getHeight() + ieVar.w.getScrollY() < ieVar.x.getBottom()) {
                        z = true;
                    }
                }
                ieVar.i(1, z);
                ieVar.w.invalidate();
                break;
            case 1:
                ((wf4) obj).run();
                break;
            case 2:
                bw5 bw5Var = (bw5) obj;
                if (bw5Var.k0 != null && (vv5Var = bw5Var.m) != null && vv5Var.isShowing()) {
                    int[] iArr = new int[2];
                    bw5Var.k0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = bw5Var.n0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        bw5Var.P();
                        break;
                    }
                }
                break;
            case 3:
                cwc cwcVar = (cwc) obj;
                if (cwcVar.i1) {
                    cwcVar.h0();
                    break;
                }
                break;
            default:
                eyc eycVar = (eyc) obj;
                PopupWindow popupWindow = eycVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    eycVar.c();
                    break;
                }
                break;
        }
    }
}
