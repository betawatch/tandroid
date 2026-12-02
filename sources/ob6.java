// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ob6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb6 b;

    public /* synthetic */ ob6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                wt3 wt3Var = qb6Var.c;
                if (wt3Var != null) {
                    wt3Var.setListSelectionHidden(true);
                    wt3Var.requestLayout();
                    break;
                }
                break;
            default:
                wt3 wt3Var2 = qb6Var.c;
                if (wt3Var2 != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (wt3Var2.isAttachedToWindow() && qb6Var.c.getCount() > qb6Var.c.getChildCount() && qb6Var.c.getChildCount() <= qb6Var.y) {
                        qb6Var.P.setInputMethodMode(2);
                        qb6Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
