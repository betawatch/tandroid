// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class id6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd6 b;

    public /* synthetic */ id6(kd6 kd6Var, byte b) {
        this.a = b;
        this.b = kd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kd6 kd6Var = this.b;
        switch (b) {
            case 0:
                eu3 eu3Var = kd6Var.c;
                if (eu3Var != null) {
                    eu3Var.setListSelectionHidden(true);
                    eu3Var.requestLayout();
                    break;
                }
                break;
            default:
                eu3 eu3Var2 = kd6Var.c;
                if (eu3Var2 != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    if (eu3Var2.isAttachedToWindow() && kd6Var.c.getCount() > kd6Var.c.getChildCount() && kd6Var.c.getChildCount() <= kd6Var.y) {
                        kd6Var.P.setInputMethodMode(2);
                        kd6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
