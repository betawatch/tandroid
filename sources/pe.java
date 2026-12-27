// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        r66 r66Var;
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
                ((jn4) obj).run();
                break;
            case 2:
                y66 y66Var = (y66) obj;
                if (y66Var.x0 != null && (r66Var = y66Var.m) != null && r66Var.isShowing()) {
                    int[] iArr = new int[2];
                    y66Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = y66Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        y66Var.R();
                        break;
                    }
                }
                break;
            case 3:
                uze uzeVar = (uze) obj;
                if (uzeVar.l1) {
                    uzeVar.h0();
                    break;
                }
                break;
            default:
                e2f e2fVar = (e2f) obj;
                PopupWindow popupWindow = e2fVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    e2fVar.c();
                    break;
                }
                break;
        }
    }
}
