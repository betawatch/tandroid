// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ar1 implements pe9 {
    public final /* synthetic */ hw1 a;

    public ar1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // pe9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        hw1 hw1Var = this.a;
        wu1 wu1Var = hw1Var.w9;
        if ((wu1Var == null || !wu1Var.z) && !hw1Var.B7()) {
            z = ((e) hw1Var).inPreviewMode;
            if (!z && !hw1Var.sb) {
                hw1Var.R4 = true;
                if (view instanceof mm1) {
                    mm1 mm1Var = (mm1) view;
                    ca7 messageObject = mm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && mm1Var.getMessageObject().D != 21 && !mm1Var.getMessageObject().X4() && mm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) hw1Var).actionBar;
                            if (!aVar.C() || (hw1Var.c8() && !z2)) {
                                view2 = view;
                                hw1Var.Sa(view2, f, f2, view2 instanceof td2 ? !((td2) view2).F2(f) : false);
                                z3 = true;
                            } else {
                                z3 = hw1Var.Z5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof td2) {
                                td2 td2Var = (td2) view2;
                                if (td2Var.getMessageObject() != null && td2Var.getMessageObject().D != 27) {
                                    hw1Var.Hc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) hw1Var).actionBar;
                if (aVar.C()) {
                }
                view2 = view;
                hw1Var.Sa(view2, f, f2, view2 instanceof td2 ? !((td2) view2).F2(f) : false);
                z3 = true;
                if (view2 instanceof td2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // pe9
    public final void g() {
    }

    @Override // pe9
    public final void n(float f) {
    }
}
