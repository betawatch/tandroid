// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sq1 implements dc9 {
    public final /* synthetic */ cw1 a;

    public sq1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // dc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        cw1 cw1Var = this.a;
        ru1 ru1Var = cw1Var.w9;
        if ((ru1Var == null || !ru1Var.z) && !cw1Var.A7()) {
            z = ((e) cw1Var).inPreviewMode;
            if (!z && !cw1Var.ob) {
                cw1Var.R4 = true;
                if (view instanceof fm1) {
                    fm1 fm1Var = (fm1) view;
                    u87 messageObject = fm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && fm1Var.getMessageObject().D != 21 && !fm1Var.getMessageObject().X4() && fm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) cw1Var).actionBar;
                            if (!aVar.B() || (cw1Var.b8() && !z2)) {
                                view2 = view;
                                cw1Var.Ra(view2, f, f2, view2 instanceof md2 ? !((md2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = cw1Var.Y5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof md2) {
                                md2 md2Var = (md2) view2;
                                if (md2Var.getMessageObject() != null && md2Var.getMessageObject().D != 27) {
                                    cw1Var.Ec(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) cw1Var).actionBar;
                if (aVar.B()) {
                }
                view2 = view;
                cw1Var.Ra(view2, f, f2, view2 instanceof md2 ? !((md2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof md2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // dc9
    public final void g() {
    }

    @Override // dc9
    public final void l(float f) {
    }
}
