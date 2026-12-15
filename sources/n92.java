// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class n92 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ q92 b;

    public n92(q92 q92Var, b32 b32Var) {
        this.b = q92Var;
        this.a = b32Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        sv7.f(this.b.J).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        kr9 kr9Var = this.b.K;
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            wl0 wl0Var = kr9Var.k4;
            kr9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof uu6)) {
                    i4++;
                } else if (wl0Var != null) {
                    kr9Var.W1(wl0Var, (uu6) obj);
                } else {
                    kr9Var.h2((uu6) obj);
                }
            }
        }
        kr9Var.k4 = null;
        b32Var.W(true);
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
