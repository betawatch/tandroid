// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        w66 w66Var;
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
                ((on4) obj).run();
                break;
            case 2:
                d76 d76Var = (d76) obj;
                if (d76Var.x0 != null && (w66Var = d76Var.m) != null && w66Var.isShowing()) {
                    int[] iArr = new int[2];
                    d76Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = d76Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        d76Var.R();
                        break;
                    }
                }
                break;
            case 3:
                dfd dfdVar = (dfd) obj;
                if (dfdVar.l1) {
                    dfdVar.h0();
                    break;
                }
                break;
            default:
                nhd nhdVar = (nhd) obj;
                PopupWindow popupWindow = nhdVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    nhdVar.c();
                    break;
                }
                break;
        }
    }
}
