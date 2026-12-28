// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class le6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne6 b;

    public /* synthetic */ le6(ne6 ne6Var, byte b) {
        this.a = b;
        this.b = ne6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ne6 ne6Var = this.b;
        switch (b) {
            case 0:
                kv3 kv3Var = ne6Var.c;
                if (kv3Var != null) {
                    kv3Var.setListSelectionHidden(true);
                    kv3Var.requestLayout();
                    break;
                }
                break;
            default:
                kv3 kv3Var2 = ne6Var.c;
                if (kv3Var2 != null) {
                    WeakHashMap weakHashMap = fef.a;
                    if (kv3Var2.isAttachedToWindow() && ne6Var.c.getCount() > ne6Var.c.getChildCount() && ne6Var.c.getChildCount() <= ne6Var.y) {
                        ne6Var.S.setInputMethodMode(2);
                        ne6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
