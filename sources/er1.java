// default package

import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class er1 implements tg9 {
    public final /* synthetic */ yv1 a;

    public er1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // tg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        yv1 yv1Var = this.a;
        ru1 ru1Var = yv1Var.D9;
        if ((ru1Var == null || !ru1Var.z) && !yv1Var.J7()) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z && !yv1Var.yb) {
                yv1Var.W4 = true;
                if (view instanceof pm1) {
                    pm1 pm1Var = (pm1) view;
                    dc7 messageObject = pm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof sgc) && pm1Var.getMessageObject().D != 21 && !pm1Var.getMessageObject().l5() && pm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) yv1Var).actionBar;
                            if (!aVar.D() || (yv1Var.m8() && !z2)) {
                                view2 = view;
                                yv1Var.cb(view2, f, f2, view2 instanceof pd2 ? !((pd2) view2).Q2(f) : false);
                                z3 = true;
                            } else {
                                z3 = yv1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof pd2) {
                                pd2 pd2Var = (pd2) view2;
                                if (pd2Var.getMessageObject() != null && pd2Var.getMessageObject().D != 27) {
                                    yv1Var.Xc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) yv1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                yv1Var.cb(view2, f, f2, view2 instanceof pd2 ? !((pd2) view2).Q2(f) : false);
                z3 = true;
                if (view2 instanceof pd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // tg9
    public final void j() {
    }

    @Override // tg9
    public final void p(float f) {
    }
}
