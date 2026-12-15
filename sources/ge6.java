// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ge6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie6 b;

    public /* synthetic */ ge6(ie6 ie6Var, byte b) {
        this.a = b;
        this.b = ie6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie6 ie6Var = this.b;
        switch (b) {
            case 0:
                uu3 uu3Var = ie6Var.c;
                if (uu3Var != null) {
                    uu3Var.setListSelectionHidden(true);
                    uu3Var.requestLayout();
                    break;
                }
                break;
            default:
                uu3 uu3Var2 = ie6Var.c;
                if (uu3Var2 != null) {
                    WeakHashMap weakHashMap = rrc.a;
                    if (uu3Var2.isAttachedToWindow() && ie6Var.c.getCount() > ie6Var.c.getChildCount() && ie6Var.c.getChildCount() <= ie6Var.y) {
                        ie6Var.P.setInputMethodMode(2);
                        ie6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
