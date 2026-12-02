// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        wx5 wx5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd pdVar = ((kd) obj).d;
                pdVar.i(0, pdVar.f != null && pdVar.w.getScrollY() > pdVar.x.getTop());
                if (pdVar.u0 != null) {
                    if (pdVar.w.getHeight() + pdVar.w.getScrollY() < pdVar.x.getBottom()) {
                        z = true;
                    }
                }
                pdVar.i(1, z);
                pdVar.w.invalidate();
                break;
            case 1:
                ((ph4) obj).run();
                break;
            case 2:
                cy5 cy5Var = (cy5) obj;
                if (cy5Var.p0 != null && (wx5Var = cy5Var.m) != null && wx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    cy5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = cy5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        cy5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                ezc ezcVar = (ezc) obj;
                if (ezcVar.i1) {
                    ezcVar.h0();
                    break;
                }
                break;
            default:
                l1d l1dVar = (l1d) obj;
                PopupWindow popupWindow = l1dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    l1dVar.c();
                    break;
                }
                break;
        }
    }
}
