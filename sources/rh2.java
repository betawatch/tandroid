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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rh2 implements x32 {
    public final /* synthetic */ yh2 a;

    public rh2(yh2 yh2Var) {
        this.a = yh2Var;
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        yh2 yh2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = yh2Var.Q1.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            p07 p07Var = (p07) selectedPhotos.values().iterator().next();
            String str = p07Var.h;
            if (str == null) {
                str = p07Var.I;
            }
            if (str != null) {
                File file = new File(kj4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = cm.e1();
                Bitmap H = py5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                oh2 oh2Var = new oh2(new mhd(file, file, ""), H, false, (byte) 2);
                oh2Var.a2 = yh2Var.X1;
                oh2Var.K1 = false;
                oh2Var.J1 = false;
                oh2Var.s1 = 0.2f;
                oh2Var.p1(yh2Var.t1.a());
                oh2Var.N1 = new qh2(this, 0 == true ? 1 : 0);
                yh2Var.L0(oh2Var);
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // x32
    public final boolean J0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // x32
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // x32
    public final void w0(Object obj) {
        oh2 oh2Var = new oh2(obj, null, true, (byte) 3);
        yh2 yh2Var = this.a;
        oh2Var.a2 = yh2Var.X1;
        oh2Var.p1(yh2Var.t1.a());
        oh2Var.N1 = new qh2(this, 1 == true ? 1 : 0);
        yh2Var.L0(oh2Var);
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
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
