// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ne(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        px5 px5Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                bf bfVar = ((oe) obj).w;
                bfVar.j(0, bfVar.f != null && bfVar.w.getScrollY() > bfVar.x.getTop());
                if (bfVar.x0 != null) {
                    if (bfVar.w.getHeight() + bfVar.w.getScrollY() < bfVar.x.getBottom()) {
                        z = true;
                    }
                }
                bfVar.j(1, z);
                bfVar.w.invalidate();
                break;
            case 1:
                ((ih4) obj).run();
                break;
            case 2:
                wx5 wx5Var = (wx5) obj;
                if (wx5Var.x0 != null && (px5Var = wx5Var.m) != null && px5Var.isShowing()) {
                    int[] iArr = new int[2];
                    wx5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = wx5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        wx5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                y1g y1gVar = (y1g) obj;
                if (y1gVar.l1) {
                    y1gVar.h0();
                    break;
                }
                break;
            default:
                d4g d4gVar = (d4g) obj;
                PopupWindow popupWindow = d4gVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    d4gVar.c();
                    break;
                }
                break;
        }
    }
}
