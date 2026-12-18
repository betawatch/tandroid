// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qa2 implements x32 {
    public final /* synthetic */ d42 a;
    public final /* synthetic */ ta2 b;

    public qa2(ta2 ta2Var, d42 d42Var) {
        this.b = ta2Var;
        this.a = d42Var;
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ky9 ky9Var = this.b.N;
        d42 d42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            mm0 mm0Var = ky9Var.n4;
            ky9Var.n4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof p07)) {
                    i4++;
                } else if (mm0Var != null) {
                    ky9Var.W1(mm0Var, (p07) obj);
                } else {
                    ky9Var.h2((p07) obj);
                }
            }
        }
        ky9Var.n4 = null;
        d42Var.V(true);
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // x32
    public final void u(o1 o1Var) {
        v18.f(this.b.M).d(o1Var);
    }

    @Override // x32
    public final void n0() {
    }

    @Override // x32
    public final void s0() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
