// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ip1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ip1(lb5 lb5Var, fd2 fd2Var, boolean z) {
        this.d = lb5Var;
        this.c = fd2Var;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                sq1 sq1Var = cv1Var.p1;
                if (sq1Var != null) {
                    sq1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return cv1Var.N6();
            default:
                lb5 lb5Var = (lb5) obj2;
                ua5 ua5Var = lb5Var.J1;
                ua5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.i4 = null;
                fd2 fd2Var = (fd2) obj;
                lb5Var.T3.h(fd2Var);
                if (lb5Var.l2) {
                    lb5Var.l2 = false;
                    lb5Var.E0(true);
                    if (this.b && fd2Var != null) {
                        ua5Var.y0(0);
                    }
                    lb5Var.l2 = true;
                } else {
                    lb5Var.E0(true);
                }
                lb5Var.b.requestLayout();
                return false;
        }
    }

    public ip1(cv1 cv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = cv1Var;
        this.c = viewTreeObserver;
    }
}
