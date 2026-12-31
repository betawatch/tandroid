// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cq1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public cq1(rd5 rd5Var, fd2 fd2Var, boolean z) {
        this.d = rd5Var;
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
                wu1 wu1Var = (wu1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                fr1 fr1Var = wu1Var.t1;
                if (fr1Var != null) {
                    fr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return wu1Var.Y6();
            default:
                rd5 rd5Var = (rd5) obj2;
                mx mxVar = rd5Var.I1;
                mxVar.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.h4 = null;
                fd2 fd2Var = (fd2) obj;
                rd5Var.S3.h(fd2Var);
                if (rd5Var.k2) {
                    rd5Var.k2 = false;
                    rd5Var.y0(true);
                    if (this.b && fd2Var != null) {
                        mxVar.B0(0);
                    }
                    rd5Var.k2 = true;
                } else {
                    rd5Var.y0(true);
                }
                rd5Var.b.requestLayout();
                return false;
        }
    }

    public cq1(wu1 wu1Var, ViewTreeObserver viewTreeObserver) {
        this.d = wu1Var;
        this.c = viewTreeObserver;
    }
}
