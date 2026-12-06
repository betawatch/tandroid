// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class l92 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ o92 b;

    public l92(o92 o92Var, b32 b32Var) {
        this.b = o92Var;
        this.a = b32Var;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        op9 op9Var = this.b.K;
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ql0 ql0Var = op9Var.k4;
            op9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof ct6)) {
                    i4++;
                } else if (ql0Var != null) {
                    op9Var.W1(ql0Var, (ct6) obj);
                } else {
                    op9Var.h2((ct6) obj);
                }
            }
        }
        op9Var.k4 = null;
        b32Var.W(true);
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // v22
    public final void n(p1 p1Var) {
        yt7.f(this.b.J).d(p1Var);
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
