// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        o06 o06Var;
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
                ((pj4) obj).run();
                break;
            case 2:
                v06 v06Var = (v06) obj;
                if (v06Var.x0 != null && (o06Var = v06Var.m) != null && o06Var.isShowing()) {
                    int[] iArr = new int[2];
                    v06Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = v06Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        v06Var.R();
                        break;
                    }
                }
                break;
            case 3:
                r3d r3dVar = (r3d) obj;
                if (r3dVar.i1) {
                    r3dVar.h0();
                    break;
                }
                break;
            default:
                a6d a6dVar = (a6d) obj;
                PopupWindow popupWindow = a6dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    a6dVar.c();
                    break;
                }
                break;
        }
    }
}
