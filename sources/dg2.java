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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dg2 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ ewb c;
    public final /* synthetic */ a55 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ji1 f;
    public final /* synthetic */ fj1 h;

    public dg2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ewb ewbVar, a55 a55Var, long j, ji1 ji1Var, fj1 fj1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = ewbVar;
        this.d = a55Var;
        this.e = j;
        this.f = ji1Var;
        this.h = fj1Var;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            vt6 vt6Var = (vt6) selectedPhotos.values().iterator().next();
            String str = vt6Var.h;
            if (str == null) {
                str = vt6Var.I;
            }
            if (str != null) {
                File file = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = am.e1();
                Bitmap H = us5.H(str, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                cg2 cg2Var = new cg2(new x4d(file, file, ""), H, false, (byte) 0);
                cg2Var.X1 = this.b;
                cg2Var.a.a = this.c;
                cg2Var.r1 = this.d;
                cg2Var.H1 = false;
                cg2Var.G1 = false;
                cg2Var.p1 = 0.2f;
                cg2Var.i1(this.e);
                cg2Var.K1 = new bg2(b32Var, this.f, (byte) 0);
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                kh0Var.e = true;
                this.h.showAsSheet(cg2Var, kh0Var);
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override // v22
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // v22
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final void o0(Object obj) {
        cg2 cg2Var = new cg2(obj, null, true, (byte) 1);
        cg2Var.X1 = this.b;
        cg2Var.a.a = this.c;
        cg2Var.r1 = this.d;
        cg2Var.i1(this.e);
        cg2Var.K1 = new bg2(this.a, this.f, (byte) 1);
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        kh0Var.e = true;
        this.h.showAsSheet(cg2Var, kh0Var);
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // v22
    public final void a0() {
    }

    @Override // v22
    public final void h0() {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
