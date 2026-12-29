// default package

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class le implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ le(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a16 a16Var;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ze zeVar = ((me) obj).w;
                zeVar.j(0, zeVar.f != null && zeVar.w.getScrollY() > zeVar.x.getTop());
                if (zeVar.x0 != null) {
                    if (zeVar.w.getHeight() + zeVar.w.getScrollY() < zeVar.x.getBottom()) {
                        z = true;
                    }
                }
                zeVar.j(1, z);
                zeVar.w.invalidate();
                break;
            case 1:
                ((oj4) obj).run();
                break;
            case 2:
                h16 h16Var = (h16) obj;
                if (h16Var.x0 != null && (a16Var = h16Var.m) != null && a16Var.isShowing()) {
                    int[] iArr = new int[2];
                    h16Var.x0.getLocationOnScreen(iArr);
                    int i = iArr[0];
                    int[] iArr2 = h16Var.A0;
                    if (i != iArr2[0] || iArr[1] != iArr2[1]) {
                        iArr2[0] = i;
                        iArr2[1] = iArr[1];
                        h16Var.R();
                        break;
                    }
                }
                break;
            case 3:
                auf aufVar = (auf) obj;
                if (aufVar.l1) {
                    aufVar.h0();
                    break;
                }
                break;
            default:
                jwf jwfVar = (jwf) obj;
                PopupWindow popupWindow = jwfVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    jwfVar.c();
                    break;
                }
                break;
        }
    }
}
