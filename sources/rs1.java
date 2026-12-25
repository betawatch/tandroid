// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rs1 implements ln9 {
    public final /* synthetic */ wx1 a;

    public rs1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // ln9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        wx1 wx1Var = this.a;
        kw1 kw1Var = wx1Var.C9;
        if ((kw1Var == null || !kw1Var.z) && !wx1Var.G7()) {
            z = ((e) wx1Var).inPreviewMode;
            if (!z && !wx1Var.xb) {
                wx1Var.V4 = true;
                if (view instanceof do1) {
                    do1 do1Var = (do1) view;
                    qh7 messageObject = do1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && do1Var.getMessageObject().D != 21 && !do1Var.getMessageObject().j5() && do1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) wx1Var).actionBar;
                            if (!aVar.E() || (wx1Var.j8() && !z2)) {
                                view2 = view;
                                wx1Var.Za(view2, f, f2, view2 instanceof dg2 ? !((dg2) view2).N2(f) : false);
                                z3 = true;
                            } else {
                                z3 = wx1Var.e6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof dg2) {
                                dg2 dg2Var = (dg2) view2;
                                if (dg2Var.getMessageObject() != null && dg2Var.getMessageObject().D != 27) {
                                    wx1Var.Sc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) wx1Var).actionBar;
                if (aVar.E()) {
                }
                view2 = view;
                wx1Var.Za(view2, f, f2, view2 instanceof dg2 ? !((dg2) view2).N2(f) : false);
                z3 = true;
                if (view2 instanceof dg2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // ln9
    public final void e() {
    }

    @Override // ln9
    public final void j(float f) {
    }
}
