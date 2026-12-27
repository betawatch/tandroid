// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ds1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ds1(nl5 nl5Var, wg2 wg2Var, boolean z) {
        this.d = nl5Var;
        this.c = wg2Var;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                jt1 jt1Var = qx1Var.t1;
                if (jt1Var != null) {
                    jt1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return qx1Var.Y6();
            default:
                nl5 nl5Var = (nl5) obj2;
                wk5 wk5Var = nl5Var.I1;
                wk5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                nl5Var.h4 = null;
                wg2 wg2Var = (wg2) obj;
                nl5Var.S3.h(wg2Var);
                if (nl5Var.k2) {
                    nl5Var.k2 = false;
                    nl5Var.z0(true);
                    if (this.b && wg2Var != null) {
                        wk5Var.B0(0);
                    }
                    nl5Var.k2 = true;
                } else {
                    nl5Var.z0(true);
                }
                nl5Var.b.requestLayout();
                return false;
        }
    }

    public ds1(qx1 qx1Var, ViewTreeObserver viewTreeObserver) {
        this.d = qx1Var;
        this.c = viewTreeObserver;
    }
}
