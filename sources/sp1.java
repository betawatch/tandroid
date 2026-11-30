// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sp1 implements c99 {
    public final /* synthetic */ cv1 a;

    public sp1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // c99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        cv1 cv1Var = this.a;
        rt1 rt1Var = cv1Var.v9;
        if ((rt1Var == null || !rt1Var.z) && !cv1Var.A7()) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z && !cv1Var.nb) {
                cv1Var.R4 = true;
                if (view instanceof fl1) {
                    fl1 fl1Var = (fl1) view;
                    y57 messageObject = fl1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && fl1Var.getMessageObject().D != 21 && !fl1Var.getMessageObject().W4() && fl1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) cv1Var).actionBar;
                            if (!aVar.z() || (cv1Var.b8() && !z2)) {
                                view2 = view;
                                cv1Var.Ra(view2, f, f2, view2 instanceof ec2 ? !((ec2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = cv1Var.X5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof ec2) {
                                ec2 ec2Var = (ec2) view2;
                                if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().D != 27) {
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
                if (aVar.z()) {
                }
                view2 = view;
                cv1Var.Ra(view2, f, f2, view2 instanceof ec2 ? !((ec2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof ec2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // c99
    public final void f() {
    }

    @Override // c99
    public final void h(float f) {
    }
}
