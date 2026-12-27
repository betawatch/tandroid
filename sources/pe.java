// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        p66 p66Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                df dfVar = ((qe) obj).w;
                dfVar.j(0, dfVar.f != null && dfVar.w.getScrollY() > dfVar.x.getTop());
                if (dfVar.x0 != null) {
                    if (dfVar.w.getHeight() + dfVar.w.getScrollY() < dfVar.x.getBottom()) {
                        z = true;
                    }
                }
                dfVar.j(1, z);
                dfVar.w.invalidate();
                break;
            case 1:
                ((in4) obj).run();
                break;
            case 2:
                w66 w66Var = (w66) obj;
                if (w66Var.x0 != null && (p66Var = w66Var.m) != null && p66Var.isShowing()) {
                    int[] iArr = new int[2];
                    w66Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = w66Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        w66Var.R();
                        break;
                    }
                }
                break;
            case 3:
                gye gyeVar = (gye) obj;
                if (gyeVar.l1) {
                    gyeVar.h0();
                    break;
                }
                break;
            default:
                p0f p0fVar = (p0f) obj;
                PopupWindow popupWindow = p0fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    p0fVar.c();
                    break;
                }
                break;
        }
    }
}
