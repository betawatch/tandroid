// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db6 b;

    public /* synthetic */ bb6(db6 db6Var, byte b) {
        this.a = b;
        this.b = db6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db6 db6Var = this.b;
        switch (b) {
            case 0:
                vt3 vt3Var = db6Var.c;
                if (vt3Var != null) {
                    vt3Var.setListSelectionHidden(true);
                    vt3Var.requestLayout();
                    break;
                }
                break;
            default:
                vt3 vt3Var2 = db6Var.c;
                if (vt3Var2 != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    if (vt3Var2.isAttachedToWindow() && db6Var.c.getCount() > db6Var.c.getChildCount() && db6Var.c.getChildCount() <= db6Var.y) {
                        db6Var.S.setInputMethodMode(2);
                        db6Var.e();
                        break;
                    }
                }
                break;
        }
    }
}
