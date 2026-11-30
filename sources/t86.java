// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v86 b;

    public /* synthetic */ t86(v86 v86Var, byte b) {
        this.a = b;
        this.b = v86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v86 v86Var = this.b;
        switch (b) {
            case 0:
                fs3 fs3Var = v86Var.c;
                if (fs3Var != null) {
                    fs3Var.setListSelectionHidden(true);
                    fs3Var.requestLayout();
                    break;
                }
                break;
            default:
                fs3 fs3Var2 = v86Var.c;
                if (fs3Var2 != null) {
                    WeakHashMap weakHashMap = zjc.a;
                    if (fs3Var2.isAttachedToWindow() && v86Var.c.getCount() > v86Var.c.getChildCount() && v86Var.c.getChildCount() <= v86Var.y) {
                        v86Var.P.setInputMethodMode(2);
                        v86Var.g();
                        break;
                    }
                }
                break;
        }
    }
}
