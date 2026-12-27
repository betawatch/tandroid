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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ki2 implements m42 {
    public final /* synthetic */ si2 a;

    public ki2(si2 si2Var) {
        this.a = si2Var;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        si2 si2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = si2Var.Q1.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            f17 f17Var = (f17) selectedPhotos.values().iterator().next();
            String str = f17Var.h;
            if (str == null) {
                str = f17Var.I;
            }
            if (str != null) {
                File file = new File(gk4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = an.f1();
                Bitmap H = lz5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                hi2 hi2Var = new hi2(new s1f(file, file, ""), H, false, (byte) 2);
                hi2Var.a2 = si2Var.X1;
                hi2Var.K1 = false;
                hi2Var.J1 = false;
                hi2Var.s1 = 0.2f;
                hi2Var.p1(si2Var.t1.a());
                hi2Var.N1 = new ji2(this, 0 == true ? 1 : 0);
                si2Var.M0(hi2Var);
            }
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // m42
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // m42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // m42
    public final void y0(Object obj) {
        hi2 hi2Var = new hi2(obj, null, true, (byte) 3);
        si2 si2Var = this.a;
        hi2Var.a2 = si2Var.X1;
        hi2Var.p1(si2Var.t1.a());
        hi2Var.N1 = new ji2(this, 1 == true ? 1 : 0);
        si2Var.M0(hi2Var);
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
