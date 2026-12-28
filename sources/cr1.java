// default package

import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cr1 implements bf9 {
    public final /* synthetic */ yv1 a;

    public cr1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // bf9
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
        qu1 qu1Var = yv1Var.D9;
        if ((qu1Var == null || !qu1Var.z) && !yv1Var.J7()) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z && !yv1Var.yb) {
                yv1Var.W4 = true;
                if (view instanceof om1) {
                    om1 om1Var = (om1) view;
                    xa7 messageObject = om1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof aec) && om1Var.getMessageObject().D != 21 && !om1Var.getMessageObject().k5() && om1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) yv1Var).actionBar;
                            if (!aVar.D() || (yv1Var.m8() && !z2)) {
                                view2 = view;
                                yv1Var.cb(view2, f, f2, view2 instanceof od2 ? !((od2) view2).O2(f) : false);
                                z3 = true;
                            } else {
                                z3 = yv1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof od2) {
                                od2 od2Var = (od2) view2;
                                if (od2Var.getMessageObject() != null && od2Var.getMessageObject().D != 27) {
                                    yv1Var.Vc(i);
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
                yv1Var.cb(view2, f, f2, view2 instanceof od2 ? !((od2) view2).O2(f) : false);
                z3 = true;
                if (view2 instanceof od2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // bf9
    public final void j() {
    }

    @Override // bf9
    public final void p(float f) {
    }
}
