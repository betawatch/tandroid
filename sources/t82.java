// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class t82 implements d22 {
    public final /* synthetic */ j22 a;
    public final /* synthetic */ w82 b;

    public t82(w82 w82Var, j22 j22Var) {
        this.b = w82Var;
        this.a = j22Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        or7.f(this.b.J).d(p1Var);
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        in9 in9Var = this.b.K;
        j22 j22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            xk0 xk0Var = in9Var.j4;
            in9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof rr6)) {
                    i4++;
                } else if (xk0Var != null) {
                    in9Var.V1(xk0Var, (rr6) obj);
                } else {
                    in9Var.g2((rr6) obj);
                }
            }
        }
        in9Var.j4 = null;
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
