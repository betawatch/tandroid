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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mg2 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ yxb c;
    public final /* synthetic */ pv2 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ mi1 f;
    public final /* synthetic */ ij1 h;

    public mg2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, yxb yxbVar, pv2 pv2Var, long j, mi1 mi1Var, ij1 ij1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = yxbVar;
        this.d = pv2Var;
        this.e = j;
        this.f = mi1Var;
        this.h = ij1Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            tu6 tu6Var = (tu6) selectedPhotos.values().iterator().next();
            String str = tu6Var.h;
            if (str == null) {
                str = tu6Var.I;
            }
            if (str != null) {
                File file = new File(wf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = rt5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                lg2 lg2Var = new lg2(new a7d(file, file, ""), H, false, (byte) 0);
                lg2Var.X1 = this.b;
                lg2Var.a.a = this.c;
                lg2Var.r1 = this.d;
                lg2Var.H1 = false;
                lg2Var.G1 = false;
                lg2Var.p1 = 0.2f;
                lg2Var.i1(this.e);
                lg2Var.K1 = new kg2(b32Var, this.f, (byte) 0);
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                kh0Var.e = true;
                this.h.showAsSheet(lg2Var, kh0Var);
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // v22
    public final void T0(Object obj) {
        lg2 lg2Var = new lg2(obj, null, true, (byte) 1);
        lg2Var.X1 = this.b;
        lg2Var.a.a = this.c;
        lg2Var.r1 = this.d;
        lg2Var.i1(this.e);
        lg2Var.K1 = new kg2(this.a, this.f, (byte) 1);
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        kh0Var.e = true;
        this.h.showAsSheet(lg2Var, kh0Var);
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
