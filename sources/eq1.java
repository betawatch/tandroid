// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eq1 implements kb9 {
    public final /* synthetic */ ov1 a;

    public eq1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // kb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        ov1 ov1Var = this.a;
        du1 du1Var = ov1Var.w9;
        if ((du1Var == null || !du1Var.z) && !ov1Var.z7()) {
            z = ((e) ov1Var).inPreviewMode;
            if (!z && !ov1Var.ob) {
                ov1Var.R4 = true;
                if (view instanceof rl1) {
                    rl1 rl1Var = (rl1) view;
                    a87 messageObject = rl1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && rl1Var.getMessageObject().D != 21 && !rl1Var.getMessageObject().W4() && rl1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) ov1Var).actionBar;
                            if (!aVar.C() || (ov1Var.a8() && !z2)) {
                                view2 = view;
                                ov1Var.Qa(view2, f, f2, view2 instanceof yc2 ? !((yc2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = ov1Var.X5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof yc2) {
                                yc2 yc2Var = (yc2) view2;
                                if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().D != 27) {
                                    ov1Var.Dc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) ov1Var).actionBar;
                if (aVar.C()) {
                }
                view2 = view;
                ov1Var.Qa(view2, f, f2, view2 instanceof yc2 ? !((yc2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof yc2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // kb9
    public final void g() {
    }

    @Override // kb9
    public final void l(float f) {
    }
}
