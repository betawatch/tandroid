// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class he6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je6 b;

    public /* synthetic */ he6(je6 je6Var, byte b) {
        this.a = b;
        this.b = je6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        je6 je6Var = this.b;
        switch (b) {
            case 0:
                vu3 vu3Var = je6Var.c;
                if (vu3Var != null) {
                    vu3Var.setListSelectionHidden(true);
                    vu3Var.requestLayout();
                    break;
                }
                break;
            default:
                vu3 vu3Var2 = je6Var.c;
                if (vu3Var2 != null) {
                    WeakHashMap weakHashMap = trc.a;
                    if (vu3Var2.isAttachedToWindow() && je6Var.c.getCount() > je6Var.c.getChildCount() && je6Var.c.getChildCount() <= je6Var.y) {
                        je6Var.P.setInputMethodMode(2);
                        je6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
