// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sp1 implements ia9 {
    public final /* synthetic */ cv1 a;

    public sp1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // ia9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        cv1 cv1Var = this.a;
        rt1 rt1Var = cv1Var.w9;
        if ((rt1Var == null || !rt1Var.z) && !cv1Var.z7()) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z && !cv1Var.ob) {
                cv1Var.R4 = true;
                if (view instanceof fl1) {
                    fl1 fl1Var = (fl1) view;
                    a77 messageObject = fl1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && fl1Var.getMessageObject().D != 21 && !fl1Var.getMessageObject().W4() && fl1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) cv1Var).actionBar;
                            if (!aVar.y() || (cv1Var.a8() && !z2)) {
                                view2 = view;
                                cv1Var.Qa(view2, f, f2, view2 instanceof fc2 ? !((fc2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = cv1Var.X5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof fc2) {
                                fc2 fc2Var = (fc2) view2;
                                if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().D != 27) {
                                    cv1Var.Ec(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) cv1Var).actionBar;
                if (aVar.y()) {
                }
                view2 = view;
                cv1Var.Qa(view2, f, f2, view2 instanceof fc2 ? !((fc2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof fc2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // ia9
    public final void g() {
    }

    @Override // ia9
    public final void i(float f) {
    }
}
