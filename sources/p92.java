// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class p92 implements z22 {
    public final /* synthetic */ f32 a;
    public final /* synthetic */ s92 b;

    public p92(s92 s92Var, f32 f32Var) {
        this.b = s92Var;
        this.a = f32Var;
    }

    @Override // z22
    public final void l(p1 p1Var) {
        dv7.f(this.b.J).d(p1Var);
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        jq9 jq9Var = this.b.K;
        f32 f32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            vl0 vl0Var = jq9Var.k4;
            jq9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof hu6)) {
                    i4++;
                } else if (vl0Var != null) {
                    jq9Var.W1(vl0Var, (hu6) obj);
                } else {
                    jq9Var.h2((hu6) obj);
                }
            }
        }
        jq9Var.k4 = null;
        f32Var.W(true);
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // z22
    public final void H() {
    }

    @Override // z22
    public final void I() {
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
