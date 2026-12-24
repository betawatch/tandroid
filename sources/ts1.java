// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ts1 implements lo9 {
    public final /* synthetic */ yx1 a;

    public ts1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // lo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        yx1 yx1Var = this.a;
        mw1 mw1Var = yx1Var.C9;
        if ((mw1Var == null || !mw1Var.z) && !yx1Var.G7()) {
            z = ((e) yx1Var).inPreviewMode;
            if (!z && !yx1Var.xb) {
                yx1Var.V4 = true;
                if (view instanceof fo1) {
                    fo1 fo1Var = (fo1) view;
                    fi7 messageObject = fo1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof TLRPC.TL_messageActionSetMessagesTTL) && fo1Var.getMessageObject().D != 21 && !fo1Var.getMessageObject().j5() && fo1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) yx1Var).actionBar;
                            if (!aVar.D() || (yx1Var.i8() && !z2)) {
                                view2 = view;
                                yx1Var.Ya(view2, f, f2, view2 instanceof eg2 ? !((eg2) view2).N2(f) : false);
                                z3 = true;
                            } else {
                                z3 = yx1Var.e6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof eg2) {
                                eg2 eg2Var = (eg2) view2;
                                if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().D != 27) {
                                    yx1Var.Rc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) yx1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                yx1Var.Ya(view2, f, f2, view2 instanceof eg2 ? !((eg2) view2).N2(f) : false);
                z3 = true;
                if (view2 instanceof eg2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // lo9
    public final void e() {
    }

    @Override // lo9
    public final void j(float f) {
    }
}
