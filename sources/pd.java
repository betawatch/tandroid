// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ly5 ly5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                wd wdVar = ((qd) obj).f;
                wdVar.l(0, wdVar.f != null && wdVar.w.getScrollY() > wdVar.x.getTop());
                if (wdVar.u0 != null) {
                    if (wdVar.w.getHeight() + wdVar.w.getScrollY() < wdVar.x.getBottom()) {
                        z = true;
                    }
                }
                wdVar.l(1, z);
                wdVar.w.invalidate();
                break;
            case 1:
                ((ei4) obj).run();
                break;
            case 2:
                sy5 sy5Var = (sy5) obj;
                if (sy5Var.x0 != null && (ly5Var = sy5Var.m) != null && ly5Var.isShowing()) {
                    int[] iArr = new int[2];
                    sy5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = sy5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        sy5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                a1d a1dVar = (a1d) obj;
                if (a1dVar.i1) {
                    a1dVar.h0();
                    break;
                }
                break;
            default:
                i3d i3dVar = (i3d) obj;
                PopupWindow popupWindow = i3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    i3dVar.c();
                    break;
                }
                break;
        }
    }
}
