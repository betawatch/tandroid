// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qq1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public qq1(xe5 xe5Var, ue2 ue2Var, boolean z) {
        this.d = xe5Var;
        this.c = ue2Var;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                as1 as1Var = hw1Var.p1;
                if (as1Var != null) {
                    as1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return hw1Var.P6();
            default:
                xe5 xe5Var = (xe5) obj2;
                ge5 ge5Var = xe5Var.F1;
                ge5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.e4 = null;
                ue2 ue2Var = (ue2) obj;
                xe5Var.P3.h(ue2Var);
                if (xe5Var.h2) {
                    xe5Var.h2 = false;
                    xe5Var.y0(true);
                    if (this.b && ue2Var != null) {
                        ge5Var.z0(0);
                    }
                    xe5Var.h2 = true;
                } else {
                    xe5Var.y0(true);
                }
                xe5Var.b.requestLayout();
                return false;
        }
    }

    public qq1(hw1 hw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = hw1Var;
        this.c = viewTreeObserver;
    }
}
