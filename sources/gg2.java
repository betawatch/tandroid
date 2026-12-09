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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gg2 implements z22 {
    public final /* synthetic */ ng2 a;

    public gg2(ng2 ng2Var) {
        this.a = ng2Var;
    }

    @Override // z22
    public final void K(Object obj) {
        dg2 dg2Var = new dg2(obj, null, true, (byte) 3);
        ng2 ng2Var = this.a;
        dg2Var.X1 = ng2Var.U1;
        dg2Var.h1(ng2Var.q1.a());
        dg2Var.K1 = new fg2(this, 1 == true ? 1 : 0);
        ng2Var.L0(dg2Var);
    }

    @Override // z22
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ng2 ng2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = ng2Var.N1.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            hu6 hu6Var = (hu6) selectedPhotos.values().iterator().next();
            String str = hu6Var.h;
            if (str == null) {
                str = hu6Var.I;
            }
            if (str != null) {
                File file = new File(hf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = vs5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                dg2 dg2Var = new dg2(new h5d(file, file, ""), H, false, (byte) 2);
                dg2Var.X1 = ng2Var.U1;
                dg2Var.H1 = false;
                dg2Var.G1 = false;
                dg2Var.p1 = 0.2f;
                dg2Var.h1(ng2Var.q1.a());
                dg2Var.K1 = new fg2(this, 0 == true ? 1 : 0);
                ng2Var.L0(dg2Var);
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // z22
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // z22
    public final void H() {
    }

    @Override // z22
    public final void I() {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
