// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        cx5 cx5Var;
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
                ((ug4) obj).run();
                break;
            case 2:
                ix5 ix5Var = (ix5) obj;
                if (ix5Var.p0 != null && (cx5Var = ix5Var.m) != null && cx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    ix5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = ix5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        ix5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                hyc hycVar = (hyc) obj;
                if (hycVar.i1) {
                    hycVar.h0();
                    break;
                }
                break;
            default:
                p0d p0dVar = (p0d) obj;
                PopupWindow popupWindow = p0dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    p0dVar.c();
                    break;
                }
                break;
        }
    }
}
