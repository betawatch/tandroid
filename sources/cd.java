// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        dw5 dw5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                id idVar = ((dd) obj).d;
                idVar.i(0, idVar.f != null && idVar.w.getScrollY() > idVar.x.getTop());
                if (idVar.u0 != null) {
                    if (idVar.w.getHeight() + idVar.w.getScrollY() < idVar.x.getBottom()) {
                        z = true;
                    }
                }
                idVar.i(1, z);
                idVar.w.invalidate();
                break;
            case 1:
                ((uf4) obj).run();
                break;
            case 2:
                jw5 jw5Var = (jw5) obj;
                if (jw5Var.p0 != null && (dw5Var = jw5Var.m) != null && dw5Var.isShowing()) {
                    int[] iArr = new int[2];
                    jw5Var.p0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = jw5Var.s0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        jw5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                dxc dxcVar = (dxc) obj;
                if (dxcVar.i1) {
                    dxcVar.h0();
                    break;
                }
                break;
            default:
                mzc mzcVar = (mzc) obj;
                PopupWindow popupWindow = mzcVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    mzcVar.c();
                    break;
                }
                break;
        }
    }
}
