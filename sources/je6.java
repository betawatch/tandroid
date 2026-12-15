// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class je6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le6 b;

    public /* synthetic */ je6(le6 le6Var, byte b) {
        this.a = b;
        this.b = le6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        le6 le6Var = this.b;
        switch (b) {
            case 0:
                vu3 vu3Var = le6Var.c;
                if (vu3Var != null) {
                    vu3Var.setListSelectionHidden(true);
                    vu3Var.requestLayout();
                    break;
                }
                break;
            default:
                vu3 vu3Var2 = le6Var.c;
                if (vu3Var2 != null) {
                    WeakHashMap weakHashMap = vrc.a;
                    if (vu3Var2.isAttachedToWindow() && le6Var.c.getCount() > le6Var.c.getChildCount() && le6Var.c.getChildCount() <= le6Var.y) {
                        le6Var.P.setInputMethodMode(2);
                        le6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
