// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lb2 implements s42 {
    public final /* synthetic */ y42 a;
    public final /* synthetic */ ob2 b;

    public lb2(ob2 ob2Var, y42 y42Var) {
        this.b = ob2Var;
        this.a = y42Var;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        az9 az9Var = this.b.N;
        y42 y42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            mn0 mn0Var = az9Var.m4;
            az9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof l17)) {
                    i4++;
                } else if (mn0Var != null) {
                    az9Var.Y1(mn0Var, (l17) obj);
                } else {
                    az9Var.j2((l17) obj);
                }
            }
        }
        az9Var.m4 = null;
        y42Var.V(true);
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // s42
    public final void u(o1 o1Var) {
        v28.f(this.b.M).d(o1Var);
    }

    @Override // s42
    public final void g0() {
    }

    @Override // s42
    public final void j0() {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
