// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qq1 implements l99 {
    public final /* synthetic */ zv1 a;

    public qq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // l99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        zv1 zv1Var = this.a;
        ou1 ou1Var = zv1Var.v9;
        if ((ou1Var == null || !ou1Var.z) && !zv1Var.B7()) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z && !zv1Var.nb) {
                zv1Var.R4 = true;
                if (view instanceof dm1) {
                    dm1 dm1Var = (dm1) view;
                    s67 messageObject = dm1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && dm1Var.getMessageObject().D != 21 && !dm1Var.getMessageObject().W4() && dm1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) zv1Var).actionBar;
                            if (!aVar.z() || (zv1Var.c8() && !z2)) {
                                view2 = view;
                                zv1Var.Sa(view2, f, f2, view2 instanceof bd2 ? !((bd2) view2).E2(f) : false);
                                z3 = true;
                            } else {
                                z3 = zv1Var.Y5(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof bd2) {
                                bd2 bd2Var = (bd2) view2;
                                if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().D != 27) {
                                    zv1Var.Gc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) zv1Var).actionBar;
                if (aVar.z()) {
                }
                view2 = view;
                zv1Var.Sa(view2, f, f2, view2 instanceof bd2 ? !((bd2) view2).E2(f) : false);
                z3 = true;
                if (view2 instanceof bd2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // l99
    public final void g() {
    }

    @Override // l99
    public final void i(float f) {
    }
}
