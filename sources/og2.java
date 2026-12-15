// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class og2 implements v22 {
    public final /* synthetic */ vg2 a;

    public og2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        vg2 vg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = vg2Var.N1.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            qu6 qu6Var = (qu6) selectedPhotos.values().iterator().next();
            String str = qu6Var.h;
            if (str == null) {
                str = qu6Var.I;
            }
            if (str != null) {
                File file = new File(uf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = pt5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                lg2 lg2Var = new lg2(new q6d(file, file, ""), H, false, (byte) 2);
                lg2Var.X1 = vg2Var.U1;
                lg2Var.H1 = false;
                lg2Var.G1 = false;
                lg2Var.p1 = 0.2f;
                lg2Var.i1(vg2Var.q1.a());
                lg2Var.K1 = new ng2(this, 0 == true ? 1 : 0);
                vg2Var.L0(lg2Var);
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // v22
    public final void T0(Object obj) {
        lg2 lg2Var = new lg2(obj, null, true, (byte) 3);
        vg2 vg2Var = this.a;
        lg2Var.X1 = vg2Var.U1;
        lg2Var.i1(vg2Var.q1.a());
        lg2Var.K1 = new ng2(this, 1 == true ? 1 : 0);
        vg2Var.L0(lg2Var);
    }

    @Override // v22
    public final boolean U1() {
        System.currentTimeMillis();
        return true;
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
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
