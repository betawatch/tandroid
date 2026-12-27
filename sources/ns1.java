// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ns1 implements fo9 {
    public final /* synthetic */ rx1 a;

    public ns1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // fo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        rx1 rx1Var = this.a;
        fw1 fw1Var = rx1Var.D9;
        if ((fw1Var == null || !fw1Var.z) && !rx1Var.J7()) {
            z = ((e) rx1Var).inPreviewMode;
            if (!z && !rx1Var.yb) {
                rx1Var.W4 = true;
                if (view instanceof zn1) {
                    zn1 zn1Var = (zn1) view;
                    vh7 messageObject = zn1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && zn1Var.getMessageObject().D != 21 && !zn1Var.getMessageObject().j5() && zn1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) rx1Var).actionBar;
                            if (!aVar.D() || (rx1Var.m8() && !z2)) {
                                view2 = view;
                                rx1Var.cb(view2, f, f2, view2 instanceof wf2 ? !((wf2) view2).O2(f) : false);
                                z3 = true;
                            } else {
                                z3 = rx1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof wf2) {
                                wf2 wf2Var = (wf2) view2;
                                if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().D != 27) {
                                    rx1Var.Vc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) rx1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                rx1Var.cb(view2, f, f2, view2 instanceof wf2 ? !((wf2) view2).O2(f) : false);
                z3 = true;
                if (view2 instanceof wf2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // fo9
    public final void g() {
    }

    @Override // fo9
    public final void j(float f) {
    }
}
