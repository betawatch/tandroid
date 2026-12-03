// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        xx5 xx5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd qdVar = ((ld) obj).d;
                qdVar.i(0, qdVar.f != null && qdVar.w.getScrollY() > qdVar.x.getTop());
                if (qdVar.u0 != null) {
                    if (qdVar.w.getHeight() + qdVar.w.getScrollY() < qdVar.x.getBottom()) {
                        z = true;
                    }
                }
                qdVar.i(1, z);
                qdVar.w.invalidate();
                break;
            case 1:
                ((ph4) obj).run();
                break;
            case 2:
                dy5 dy5Var = (dy5) obj;
                if (dy5Var.p0 != null && (xx5Var = dy5Var.m) != null && xx5Var.isShowing()) {
                    int[] iArr = new int[2];
                    dy5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = dy5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        dy5Var.R();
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
