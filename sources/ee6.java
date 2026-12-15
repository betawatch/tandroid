// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ee6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge6 b;

    public /* synthetic */ ee6(ge6 ge6Var, byte b) {
        this.a = b;
        this.b = ge6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ge6 ge6Var = this.b;
        switch (b) {
            case 0:
                su3 su3Var = ge6Var.c;
                if (su3Var != null) {
                    su3Var.setListSelectionHidden(true);
                    su3Var.requestLayout();
                    break;
                }
                break;
            default:
                su3 su3Var2 = ge6Var.c;
                if (su3Var2 != null) {
                    WeakHashMap weakHashMap = jrc.a;
                    if (su3Var2.isAttachedToWindow() && ge6Var.c.getCount() > ge6Var.c.getChildCount() && ge6Var.c.getChildCount() <= ge6Var.y) {
                        ge6Var.P.setInputMethodMode(2);
                        ge6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
