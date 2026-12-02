// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                ct3 ct3Var = wa6Var.c;
                if (ct3Var != null) {
                    ct3Var.setListSelectionHidden(true);
                    ct3Var.requestLayout();
                    break;
                }
                break;
            default:
                ct3 ct3Var2 = wa6Var.c;
                if (ct3Var2 != null) {
                    WeakHashMap weakHashMap = pmc.a;
                    if (ct3Var2.isAttachedToWindow() && wa6Var.c.getCount() > wa6Var.c.getChildCount() && wa6Var.c.getChildCount() <= wa6Var.y) {
                        wa6Var.P.setInputMethodMode(2);
                        wa6Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
