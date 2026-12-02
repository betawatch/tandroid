// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        bx5 bx5Var;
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
                ((tg4) obj).run();
                break;
            case 2:
                hx5 hx5Var = (hx5) obj;
                if (hx5Var.p0 != null && (bx5Var = hx5Var.m) != null && bx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    hx5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = hx5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        hx5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                iyc iycVar = (iyc) obj;
                if (iycVar.i1) {
                    iycVar.h0();
                    break;
                }
                break;
            default:
                q0d q0dVar = (q0d) obj;
                PopupWindow popupWindow = q0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    q0dVar.c();
                    break;
                }
                break;
        }
    }
}
