// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q96 b;

    public /* synthetic */ o96(q96 q96Var, byte b) {
        this.a = b;
        this.b = q96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q96 q96Var = this.b;
        switch (b) {
            case 0:
                dt3 dt3Var = q96Var.c;
                if (dt3Var != null) {
                    dt3Var.setListSelectionHidden(true);
                    dt3Var.requestLayout();
                    break;
                }
                break;
            default:
                dt3 dt3Var2 = q96Var.c;
                if (dt3Var2 != null) {
                    WeakHashMap weakHashMap = lkc.a;
                    if (dt3Var2.isAttachedToWindow() && q96Var.c.getCount() > q96Var.c.getChildCount() && q96Var.c.getChildCount() <= q96Var.y) {
                        q96Var.P.setInputMethodMode(2);
                        q96Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
