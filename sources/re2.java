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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class re2 implements q12 {
    public final /* synthetic */ ye2 a;

    public re2(ye2 ye2Var) {
        this.a = ye2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ye2 ye2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = ye2Var.R1.d2.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            uq6 uq6Var = (uq6) selectedPhotos.values().iterator().next();
            String str = uq6Var.h;
            if (str == null) {
                str = uq6Var.I;
            }
            if (str != null) {
                File file = new File(zc4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = hl.c1();
                Bitmap G = lp5.G(str, null, (float) c1.x, (float) c1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                oe2 oe2Var = new oe2(new m0d(file, file, ""), G, false, (byte) 2);
                oe2Var.X1 = ye2Var.Y1;
                oe2Var.H1 = false;
                oe2Var.G1 = false;
                oe2Var.p1 = 0.2f;
                oe2Var.g1(ye2Var.u1.a());
                oe2Var.K1 = new qe2(this, 0 == true ? 1 : 0);
                ye2Var.R0(oe2Var);
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    @Override // q12
    public final boolean O0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override // q12
    public final void v0(Object obj) {
        oe2 oe2Var = new oe2(obj, null, true, (byte) 3);
        ye2 ye2Var = this.a;
        oe2Var.X1 = ye2Var.Y1;
        oe2Var.g1(ye2Var.u1.a());
        oe2Var.K1 = new qe2(this, 1 == true ? 1 : 0);
        ye2Var.R0(oe2Var);
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // q12
    public final void m0() {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
