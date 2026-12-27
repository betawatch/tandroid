// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ms1 implements gn9 {
    public final /* synthetic */ qx1 a;

    public ms1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        qx1 qx1Var = this.a;
        ew1 ew1Var = qx1Var.D9;
        if ((ew1Var == null || !ew1Var.z) && !qx1Var.J7()) {
            z = ((e) qx1Var).inPreviewMode;
            if (!z && !qx1Var.yb) {
                qx1Var.W4 = true;
                if (view instanceof yn1) {
                    yn1 yn1Var = (yn1) view;
                    hh7 messageObject = yn1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && yn1Var.getMessageObject().D != 21 && !yn1Var.getMessageObject().j5() && yn1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) qx1Var).actionBar;
                            if (!aVar.D() || (qx1Var.m8() && !z2)) {
                                view2 = view;
                                qx1Var.cb(view2, f, f2, view2 instanceof vf2 ? !((vf2) view2).O2(f) : false);
                                z3 = true;
                            } else {
                                z3 = qx1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof vf2) {
                                vf2 vf2Var = (vf2) view2;
                                if (vf2Var.getMessageObject() != null && vf2Var.getMessageObject().D != 27) {
                                    qx1Var.Vc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) qx1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                qx1Var.cb(view2, f, f2, view2 instanceof vf2 ? !((vf2) view2).O2(f) : false);
                z3 = true;
                if (view2 instanceof vf2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // gn9
    public final void g() {
    }

    @Override // gn9
    public final void j(float f) {
    }
}
