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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kf2 implements d22 {
    public final /* synthetic */ rf2 a;

    public kf2(rf2 rf2Var) {
        this.a = rf2Var;
    }

    @Override // d22
    public final boolean B0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // d22
    public final void f0(Object obj) {
        hf2 hf2Var = new hf2(obj, null, true, (byte) 3);
        rf2 rf2Var = this.a;
        hf2Var.X1 = rf2Var.U1;
        hf2Var.g1(rf2Var.q1.a());
        hf2Var.K1 = new jf2(this, 1 == true ? 1 : 0);
        rf2Var.L0(hf2Var);
    }

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        rf2 rf2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = rf2Var.N1.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            sr6 sr6Var = (sr6) selectedPhotos.values().iterator().next();
            String str = sr6Var.h;
            if (str == null) {
                str = sr6Var.I;
            }
            if (str != null) {
                File file = new File(vd4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = gl.c1();
                Bitmap G = iq5.G(str, null, (float) c1.x, (float) c1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                hf2 hf2Var = new hf2(new p1d(file, file, ""), G, false, (byte) 2);
                hf2Var.X1 = rf2Var.U1;
                hf2Var.H1 = false;
                hf2Var.G1 = false;
                hf2Var.p1 = 0.2f;
                hf2Var.g1(rf2Var.q1.a());
                hf2Var.K1 = new jf2(this, 0 == true ? 1 : 0);
                rf2Var.L0(hf2Var);
            }
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override // d22
    public final void L() {
    }

    @Override // d22
    public final void b0() {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
