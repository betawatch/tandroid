// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ok6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;

    public /* synthetic */ ok6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                ky3 ky3Var = qk6Var.c;
                if (ky3Var != null) {
                    ky3Var.setListSelectionHidden(true);
                    ky3Var.requestLayout();
                    break;
                }
                break;
            default:
                ky3 ky3Var2 = qk6Var.c;
                if (ky3Var2 != null) {
                    WeakHashMap weakHashMap = dme.a;
                    if (ky3Var2.isAttachedToWindow() && qk6Var.c.getCount() > qk6Var.c.getChildCount() && qk6Var.c.getChildCount() <= qk6Var.y) {
                        qk6Var.S.setInputMethodMode(2);
                        qk6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}
