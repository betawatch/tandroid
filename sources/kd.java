// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        gy5 gy5Var;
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
                ((ai4) obj).run();
                break;
            case 2:
                ny5 ny5Var = (ny5) obj;
                if (ny5Var.w0 != null && (gy5Var = ny5Var.m) != null && gy5Var.isShowing()) {
                    int[] iArr = new int[2];
                    ny5Var.w0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = ny5Var.z0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        ny5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                t0d t0dVar = (t0d) obj;
                if (t0dVar.i1) {
                    t0dVar.h0();
                    break;
                }
                break;
            default:
                b3d b3dVar = (b3d) obj;
                PopupWindow popupWindow = b3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    b3dVar.c();
                    break;
                }
                break;
        }
    }
}
