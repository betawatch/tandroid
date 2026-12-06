// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ec6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc6 b;

    public /* synthetic */ ec6(gc6 gc6Var, byte b) {
        this.a = b;
        this.b = gc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc6 gc6Var = this.b;
        switch (b) {
            case 0:
                cu3 cu3Var = gc6Var.c;
                if (cu3Var != null) {
                    cu3Var.setListSelectionHidden(true);
                    cu3Var.requestLayout();
                    break;
                }
                break;
            default:
                cu3 cu3Var2 = gc6Var.c;
                if (cu3Var2 != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    if (cu3Var2.isAttachedToWindow() && gc6Var.c.getCount() > gc6Var.c.getChildCount() && gc6Var.c.getChildCount() <= gc6Var.y) {
                        gc6Var.P.setInputMethodMode(2);
                        gc6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
