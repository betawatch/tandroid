// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ua6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa6 b;

    public /* synthetic */ ua6(wa6 wa6Var, byte b) {
        this.a = b;
        this.b = wa6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa6 wa6Var = this.b;
        switch (b) {
            case 0:
                dt3 dt3Var = wa6Var.c;
                if (dt3Var != null) {
                    dt3Var.setListSelectionHidden(true);
                    dt3Var.requestLayout();
                    break;
                }
                break;
            default:
                dt3 dt3Var2 = wa6Var.c;
                if (dt3Var2 != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    if (dt3Var2.isAttachedToWindow() && wa6Var.c.getCount() > wa6Var.c.getChildCount() && wa6Var.c.getChildCount() <= wa6Var.y) {
                        wa6Var.P.setInputMethodMode(2);
                        wa6Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
