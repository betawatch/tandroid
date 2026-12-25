// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class is1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public is1(ul5 ul5Var, eh2 eh2Var, boolean z) {
        this.d = ul5Var;
        this.c = eh2Var;
        this.b = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wx1 wx1Var = (wx1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                ot1 ot1Var = wx1Var.t1;
                if (ot1Var != null) {
                    ot1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return wx1Var.V6();
            default:
                ul5 ul5Var = (ul5) obj2;
                dl5 dl5Var = ul5Var.I1;
                dl5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.h4 = null;
                eh2 eh2Var = (eh2) obj;
                ul5Var.S3.h(eh2Var);
                if (ul5Var.k2) {
                    ul5Var.k2 = false;
                    ul5Var.z0(true);
                    if (this.b && eh2Var != null) {
                        dl5Var.B0(0);
                    }
                    ul5Var.k2 = true;
                } else {
                    ul5Var.z0(true);
                }
                ul5Var.b.requestLayout();
                return false;
        }
    }

    public is1(wx1 wx1Var, ViewTreeObserver viewTreeObserver) {
        this.d = wx1Var;
        this.c = viewTreeObserver;
    }
}
