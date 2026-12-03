// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ nb6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                wt3 wt3Var = pb6Var.c;
                if (wt3Var != null) {
                    wt3Var.setListSelectionHidden(true);
                    wt3Var.requestLayout();
                    break;
                }
                break;
            default:
                wt3 wt3Var2 = pb6Var.c;
                if (wt3Var2 != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    if (wt3Var2.isAttachedToWindow() && pb6Var.c.getCount() > pb6Var.c.getChildCount() && pb6Var.c.getChildCount() <= pb6Var.y) {
                        pb6Var.P.setInputMethodMode(2);
                        pb6Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
