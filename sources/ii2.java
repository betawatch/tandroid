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
public final class ii2 implements m42 {
    public final /* synthetic */ s42 a;
    public final /* synthetic */ goc b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ jb5 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ xj1 f;
    public final /* synthetic */ tk1 h;

    public ii2(s42 s42Var, goc gocVar, bqd bqdVar, jb5 jb5Var, long j, xj1 xj1Var, tk1 tk1Var) {
        this.a = s42Var;
        this.b = gocVar;
        this.c = bqdVar;
        this.d = jb5Var;
        this.e = j;
        this.f = xj1Var;
        this.h = tk1Var;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s42 s42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = s42Var.s1.getSelectedPhotos();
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
                hi2 hi2Var = new hi2(new s1f(file, file, ""), H, false, (byte) 0);
                hi2Var.a2 = this.b;
                hi2Var.a.a = this.c;
                hi2Var.u1 = this.d;
                hi2Var.K1 = false;
                hi2Var.J1 = false;
                hi2Var.s1 = 0.2f;
                hi2Var.p1(this.e);
                hi2Var.N1 = new gi2(s42Var, this.f, (byte) 0);
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                ti0Var.e = true;
                this.h.showAsSheet(hi2Var, ti0Var);
                s42Var.dismiss();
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
        hi2 hi2Var = new hi2(obj, null, true, (byte) 1);
        hi2Var.a2 = this.b;
        hi2Var.a.a = this.c;
        hi2Var.u1 = this.d;
        hi2Var.p1(this.e);
        hi2Var.N1 = new gi2(this.a, this.f, (byte) 1);
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        ti0Var.e = true;
        this.h.showAsSheet(hi2Var, ti0Var);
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
