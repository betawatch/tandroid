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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ag2 implements v22 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ bu9 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ hi1 f;
    public final /* synthetic */ dj1 h;

    public ag2(b32 b32Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, nvb nvbVar, bu9 bu9Var, long j, hi1 hi1Var, dj1 dj1Var) {
        this.a = b32Var;
        this.b = tL_premium_boostsStatus;
        this.c = nvbVar;
        this.d = bu9Var;
        this.e = j;
        this.f = hi1Var;
        this.h = dj1Var;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ct6 ct6Var = (ct6) selectedPhotos.values().iterator().next();
            String str = ct6Var.h;
            if (str == null) {
                str = ct6Var.I;
            }
            if (str != null) {
                File file = new File(df4.A(4), Utilities.b.nextInt() + ".jpg");
                Point d1 = ul.d1();
                Bitmap H = rr5.H(str, null, (float) d1.x, (float) d1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                zf2 zf2Var = new zf2(new l4d(file, file, ""), H, false, (byte) 0);
                zf2Var.X1 = this.b;
                zf2Var.a.a = this.c;
                zf2Var.r1 = this.d;
                zf2Var.H1 = false;
                zf2Var.G1 = false;
                zf2Var.p1 = 0.2f;
                zf2Var.h1(this.e);
                zf2Var.K1 = new yf2(b32Var, this.f, (byte) 0);
                eh0 eh0Var = new eh0();
                eh0Var.a = true;
                eh0Var.e = true;
                this.h.showAsSheet(zf2Var, eh0Var);
                b32Var.dismiss();
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override // v22
    public final boolean I0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // v22
    public final void h0(Object obj) {
        zf2 zf2Var = new zf2(obj, null, true, (byte) 1);
        zf2Var.X1 = this.b;
        zf2Var.a.a = this.c;
        zf2Var.r1 = this.d;
        zf2Var.h1(this.e);
        zf2Var.K1 = new yf2(this.a, this.f, (byte) 1);
        eh0 eh0Var = new eh0();
        eh0Var.a = true;
        eh0Var.e = true;
        this.h.showAsSheet(zf2Var, eh0Var);
    }

    @Override // v22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
