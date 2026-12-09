// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld6 b;

    public /* synthetic */ jd6(ld6 ld6Var, byte b) {
        this.a = b;
        this.b = ld6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ld6 ld6Var = this.b;
        switch (b) {
            case 0:
                gu3 gu3Var = ld6Var.c;
                if (gu3Var != null) {
                    gu3Var.setListSelectionHidden(true);
                    gu3Var.requestLayout();
                    break;
                }
                break;
            default:
                gu3 gu3Var2 = ld6Var.c;
                if (gu3Var2 != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    if (gu3Var2.isAttachedToWindow() && ld6Var.c.getCount() > ld6Var.c.getChildCount() && ld6Var.c.getChildCount() <= ld6Var.y) {
                        ld6Var.P.setInputMethodMode(2);
                        ld6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
