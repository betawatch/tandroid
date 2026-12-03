// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rq1 implements cc9 {
    public final /* synthetic */ bw1 a;

    public rq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        bw1 bw1Var = this.a;
        qu1 qu1Var = bw1Var.w9;
        if ((qu1Var == null || !qu1Var.z) && !bw1Var.A7()) {
            z = ((e) bw1Var).inPreviewMode;
            if (!z && !bw1Var.ob) {
                bw1Var.R4 = true;
                if (view instanceof em1) {
                    em1 em1Var = (em1) view;
                    s87 messageObject = em1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && em1Var.getMessageObject().D != 21 && !em1Var.getMessageObject().W4() && em1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) bw1Var).actionBar;
                            if (!aVar.B() || (bw1Var.b8() && !z2)) {
                                view2 = view;
                                bw1Var.Ra(view2, f, f2, view2 instanceof ld2 ? !((ld2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = bw1Var.Y5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof ld2) {
                                ld2 ld2Var = (ld2) view2;
                                if (ld2Var.getMessageObject() != null && ld2Var.getMessageObject().D != 27) {
                                    bw1Var.Fc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) bw1Var).actionBar;
                if (aVar.B()) {
                }
                view2 = view;
                bw1Var.Ra(view2, f, f2, view2 instanceof ld2 ? !((ld2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof ld2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // cc9
    public final void g() {
    }

    @Override // cc9
    public final void l(float f) {
    }
}
