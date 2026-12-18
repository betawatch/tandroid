// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ nj6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                jx3 jx3Var = pj6Var.c;
                if (jx3Var != null) {
                    jx3Var.setListSelectionHidden(true);
                    jx3Var.requestLayout();
                    break;
                }
                break;
            default:
                jx3 jx3Var2 = pj6Var.c;
                if (jx3Var2 != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    if (jx3Var2.isAttachedToWindow() && pj6Var.c.getCount() > pj6Var.c.getChildCount() && pj6Var.c.getChildCount() <= pj6Var.y) {
                        pj6Var.S.setInputMethodMode(2);
                        pj6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
