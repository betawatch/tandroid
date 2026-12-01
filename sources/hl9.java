// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hl9 implements d22 {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ ql9 b;

    public hl9(ql9 ql9Var, j22 j22Var) {
        this.b = ql9Var;
        this.a = j22Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        nr7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        ql9 ql9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            hn9 hn9Var = ql9Var.Q;
            xk0 xk0Var = hn9Var.j4;
            hn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof sr6) {
                    hn9 hn9Var2 = ql9Var.Q;
                    if (xk0Var != null) {
                        hn9Var2.V1(xk0Var, (sr6) obj);
                    } else {
                        hn9Var2.g2((sr6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        ql9Var.Q.j4 = null;
        j22Var.W(true);
    }

    @Override // d22
    public final void L() {
    }

    @Override // d22
    public final void b0() {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
