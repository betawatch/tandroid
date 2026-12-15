// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class gp9 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ pp9 b;

    public gp9(pp9 pp9Var, b32 b32Var) {
        this.b = pp9Var;
        this.a = b32Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        ov7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        pp9 pp9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            gr9 gr9Var = pp9Var.Q;
            wl0 wl0Var = gr9Var.k4;
            gr9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof qu6) {
                    gr9 gr9Var2 = pp9Var.Q;
                    if (wl0Var != null) {
                        gr9Var2.W1(wl0Var, (qu6) obj);
                    } else {
                        gr9Var2.h2((qu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        pp9Var.Q.k4 = null;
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
