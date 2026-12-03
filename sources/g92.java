// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class g92 implements q22 {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ j92 b;

    public g92(j92 j92Var, w22 w22Var) {
        this.b = j92Var;
        this.a = w22Var;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        ds7.f(this.b.J).d(p1Var);
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        xn9 xn9Var = this.b.K;
        w22 w22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            jl0 jl0Var = xn9Var.j4;
            xn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof ks6)) {
                    i4++;
                } else if (jl0Var != null) {
                    xn9Var.W1(jl0Var, (ks6) obj);
                } else {
                    xn9Var.h2((ks6) obj);
                }
            }
        }
        xn9Var.j4 = null;
        w22Var.W(true);
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
