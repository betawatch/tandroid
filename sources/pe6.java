// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pe6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re6 b;

    public /* synthetic */ pe6(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        re6 re6Var = this.b;
        switch (b) {
            case 0:
                lv3 lv3Var = re6Var.c;
                if (lv3Var != null) {
                    lv3Var.setListSelectionHidden(true);
                    lv3Var.requestLayout();
                    break;
                }
                break;
            default:
                lv3 lv3Var2 = re6Var.c;
                if (lv3Var2 != null) {
                    WeakHashMap weakHashMap = cif.a;
                    if (lv3Var2.isAttachedToWindow() && re6Var.c.getCount() > re6Var.c.getChildCount() && re6Var.c.getChildCount() <= re6Var.y) {
                        re6Var.S.setInputMethodMode(2);
                        re6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
