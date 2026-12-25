// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;

    public /* synthetic */ uk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                py3 py3Var = wk6Var.c;
                if (py3Var != null) {
                    py3Var.setListSelectionHidden(true);
                    py3Var.requestLayout();
                    break;
                }
                break;
            default:
                py3 py3Var2 = wk6Var.c;
                if (py3Var2 != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    if (py3Var2.isAttachedToWindow() && wk6Var.c.getCount() > wk6Var.c.getChildCount() && wk6Var.c.getChildCount() <= wk6Var.y) {
                        wk6Var.S.setInputMethodMode(2);
                        wk6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
