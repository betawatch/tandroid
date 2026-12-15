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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
            wu6 wu6Var = (wu6) selectedPhotos.values().iterator().next();
            String str = wu6Var.h;
            if (str == null) {
                str = wu6Var.I;
            }
            if (str != null) {
                File file = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = ut5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                lg2 lg2Var = new lg2(new e7d(file, file, ""), H, false, (byte) 2);
                lg2Var.X1 = vg2Var.U1;
                lg2Var.H1 = false;
                lg2Var.G1 = false;
                lg2Var.p1 = 0.2f;
                lg2Var.i1(vg2Var.q1.a());
                lg2Var.K1 = new ng2(this, 0 == true ? 1 : 0);
                vg2Var.L0(lg2Var);
            }
        } catch (Throwable th) {
            cg4.g(th, true);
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
