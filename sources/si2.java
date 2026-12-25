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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class si2 implements s42 {
    public final /* synthetic */ aj2 a;

    public si2(aj2 aj2Var) {
        this.a = aj2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        aj2 aj2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = aj2Var.Q1.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            l17 l17Var = (l17) selectedPhotos.values().iterator().next();
            String str = l17Var.h;
            if (str == null) {
                str = l17Var.I;
            }
            if (str != null) {
                File file = new File(mk4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = cn.f1();
                Bitmap H = sz5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                pi2 pi2Var = new pi2(new rid(file, file, ""), H, false, (byte) 2);
                pi2Var.a2 = aj2Var.X1;
                pi2Var.K1 = false;
                pi2Var.J1 = false;
                pi2Var.s1 = 0.2f;
                pi2Var.p1(aj2Var.t1.a());
                pi2Var.N1 = new ri2(this, 0 == true ? 1 : 0);
                aj2Var.M0(pi2Var);
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // s42
    public final boolean M0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // s42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // s42
    public final void x0(Object obj) {
        pi2 pi2Var = new pi2(obj, null, true, (byte) 3);
        aj2 aj2Var = this.a;
        pi2Var.a2 = aj2Var.X1;
        pi2Var.p1(aj2Var.t1.a());
        pi2Var.N1 = new ri2(this, 1 == true ? 1 : 0);
        aj2Var.M0(pi2Var);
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
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
