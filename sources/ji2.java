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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ji2 implements n42 {
    public final /* synthetic */ t42 a;
    public final /* synthetic */ opc b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ kb5 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ yj1 f;
    public final /* synthetic */ uk1 h;

    public ji2(t42 t42Var, opc opcVar, krd krdVar, kb5 kb5Var, long j, yj1 yj1Var, uk1 uk1Var) {
        this.a = t42Var;
        this.b = opcVar;
        this.c = krdVar;
        this.d = kb5Var;
        this.e = j;
        this.f = yj1Var;
        this.h = uk1Var;
    }

    @Override // n42
    public final boolean I() {
        return false;
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            t17 t17Var = (t17) selectedPhotos.values().iterator().next();
            String str = t17Var.h;
            if (str == null) {
                str = t17Var.I;
            }
            if (str != null) {
                File file = new File(hk4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = an.f1();
                Bitmap H = nz5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                ii2 ii2Var = new ii2(new h3f(file, file, ""), H, false, (byte) 0);
                ii2Var.a2 = this.b;
                ii2Var.a.a = this.c;
                ii2Var.u1 = this.d;
                ii2Var.K1 = false;
                ii2Var.J1 = false;
                ii2Var.s1 = 0.2f;
                ii2Var.p1(this.e);
                ii2Var.N1 = new hi2(t42Var, this.f, (byte) 0);
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                ti0Var.e = true;
                this.h.showAsSheet(ii2Var, ti0Var);
                t42Var.dismiss();
            }
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override // n42
    public final boolean K0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // n42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // n42
    public final void z0(Object obj) {
        ii2 ii2Var = new ii2(obj, null, true, (byte) 1);
        ii2Var.a2 = this.b;
        ii2Var.a.a = this.c;
        ii2Var.u1 = this.d;
        ii2Var.p1(this.e);
        ii2Var.N1 = new hi2(this.a, this.f, (byte) 1);
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        ti0Var.e = true;
        this.h.showAsSheet(ii2Var, ti0Var);
    }

    @Override // n42
    public final void N() {
    }

    @Override // n42
    public final void m0() {
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
