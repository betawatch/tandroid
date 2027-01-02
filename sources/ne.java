// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        nv5 nv5Var;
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
                ((pf4) obj).run();
                break;
            case 2:
                uv5 uv5Var = (uv5) obj;
                if (uv5Var.x0 != null && (nv5Var = uv5Var.m) != null && nv5Var.isShowing()) {
                    int[] iArr = new int[2];
                    uv5Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = uv5Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        uv5Var.R();
                        break;
                    }
                }
                break;
            case 3:
                u1g u1gVar = (u1g) obj;
                if (u1gVar.l1) {
                    u1gVar.h0();
                    break;
                }
                break;
            default:
                a4g a4gVar = (a4g) obj;
                PopupWindow popupWindow = a4gVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    a4gVar.c();
                    break;
                }
                break;
        }
    }
}
