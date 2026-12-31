// default package

import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lq1 implements ib9, ot1 {
    public final /* synthetic */ wu1 a;

    public /* synthetic */ lq1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // ot1
    public final void I(int i) {
        this.a.k(i, 0, true, 0, true, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        wu1 wu1Var = this.a;
        tt1 tt1Var = wu1Var.D9;
        if ((tt1Var == null || !tt1Var.z) && !wu1Var.J7()) {
            z = ((e) wu1Var).inPreviewMode;
            if (!z && !wu1Var.yb) {
                wu1Var.W4 = true;
                if (view instanceof wl1) {
                    wl1 wl1Var = (wl1) view;
                    z77 messageObject = wl1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof edc) && wl1Var.getMessageObject().D != 21 && !wl1Var.getMessageObject().l5() && wl1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) wu1Var).actionBar;
                            if (!aVar.D() || (wu1Var.m8() && !z2)) {
                                view2 = view;
                                wu1Var.cb(view2, f, f2, view2 instanceof hc2 ? !((hc2) view2).Q2(f) : false);
                                z3 = true;
                            } else {
                                z3 = wu1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof hc2) {
                                hc2 hc2Var = (hc2) view2;
                                if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().D != 27) {
                                    wu1Var.Xc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) wu1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                wu1Var.cb(view2, f, f2, view2 instanceof hc2 ? !((hc2) view2).Q2(f) : false);
                z3 = true;
                if (view2 instanceof hc2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // ot1
    public final void w(String str) {
        this.a.Da(str, false);
    }

    @Override // ib9
    public final void g() {
    }

    @Override // ib9
    public final void h(float f) {
    }

    @Override // ot1
    public final void t(boolean z, boolean z2) {
    }
}
