// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        z06 z06Var;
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
                ((ui4) obj).run();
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
                x6d x6dVar = (x6d) obj;
                if (x6dVar.i1) {
                    x6dVar.h0();
                    break;
                }
                break;
            default:
                h9d h9dVar = (h9d) obj;
                PopupWindow popupWindow = h9dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    h9dVar.c();
                    break;
                }
                break;
        }
    }
}
