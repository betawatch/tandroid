// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk6 b;

    public /* synthetic */ qk6(sk6 sk6Var, byte b) {
        this.a = b;
        this.b = sk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sk6 sk6Var = this.b;
        switch (b) {
            case 0:
                ly3 ly3Var = sk6Var.c;
                if (ly3Var != null) {
                    ly3Var.setListSelectionHidden(true);
                    ly3Var.requestLayout();
                    break;
                }
                break;
            default:
                ly3 ly3Var2 = sk6Var.c;
                if (ly3Var2 != null) {
                    WeakHashMap weakHashMap = sne.a;
                    if (ly3Var2.isAttachedToWindow() && sk6Var.c.getCount() > sk6Var.c.getChildCount() && sk6Var.c.getChildCount() <= sk6Var.y) {
                        sk6Var.S.setInputMethodMode(2);
                        sk6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
