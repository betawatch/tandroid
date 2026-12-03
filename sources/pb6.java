// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb6 b;

    public /* synthetic */ pb6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                xt3 xt3Var = rb6Var.c;
                if (xt3Var != null) {
                    xt3Var.setListSelectionHidden(true);
                    xt3Var.requestLayout();
                    break;
                }
                break;
            default:
                xt3 xt3Var2 = rb6Var.c;
                if (xt3Var2 != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (xt3Var2.isAttachedToWindow() && rb6Var.c.getCount() > rb6Var.c.getChildCount() && rb6Var.c.getChildCount() <= rb6Var.y) {
                        rb6Var.P.setInputMethodMode(2);
                        rb6Var.h();
                        break;
                    }
                }
                break;
        }
    }
}
