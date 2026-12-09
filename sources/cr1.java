// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cr1 implements ye9 {
    public final /* synthetic */ kw1 a;

    public cr1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // ye9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        kw1 kw1Var = this.a;
        zu1 zu1Var = kw1Var.w9;
        if ((zu1Var == null || !zu1Var.z) && !kw1Var.A7()) {
            z = ((e) kw1Var).inPreviewMode;
            if (!z && !kw1Var.ob) {
                kw1Var.R4 = true;
                if (view instanceof pm1) {
                    pm1 pm1Var = (pm1) view;
                    pa7 messageObject = pm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && pm1Var.getMessageObject().D != 21 && !pm1Var.getMessageObject().X4() && pm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) kw1Var).actionBar;
                            if (!aVar.C() || (kw1Var.b8() && !z2)) {
                                view2 = view;
                                kw1Var.Ra(view2, f, f2, view2 instanceof vd2 ? !((vd2) view2).C2(f) : false);
                                z3 = true;
                            } else {
                                z3 = kw1Var.Y5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof vd2) {
                                vd2 vd2Var = (vd2) view2;
                                if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().D != 27) {
                                    kw1Var.Gc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) kw1Var).actionBar;
                if (aVar.C()) {
                }
                view2 = view;
                kw1Var.Ra(view2, f, f2, view2 instanceof vd2 ? !((vd2) view2).C2(f) : false);
                z3 = true;
                if (view2 instanceof vd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // ye9
    public final void j() {
    }

    @Override // ye9
    public final void o(float f) {
    }
}
