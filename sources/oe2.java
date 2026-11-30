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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oe2 implements q12 {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ kqb c;
    public final /* synthetic */ t05 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ch1 f;
    public final /* synthetic */ yh1 h;

    public oe2(s12 s12Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, kqb kqbVar, t05 t05Var, long j, ch1 ch1Var, yh1 yh1Var) {
        this.a = s12Var;
        this.b = tL_premium_boostsStatus;
        this.c = kqbVar;
        this.d = t05Var;
        this.e = j;
        this.f = ch1Var;
        this.h = yh1Var;
    }

    @Override // q12
    public final boolean E0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override // q12
    public final void e0(Object obj) {
        ne2 ne2Var = new ne2(obj, null, true, (byte) 1);
        ne2Var.X1 = this.b;
        ne2Var.a.a = this.c;
        ne2Var.r1 = this.d;
        ne2Var.g1(this.e);
        ne2Var.K1 = new me2(this.a, this.f, (byte) 1);
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        bg0Var.e = true;
        this.h.showAsSheet(ne2Var, bg0Var);
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            rp6 rp6Var = (rp6) selectedPhotos.values().iterator().next();
            String str = rp6Var.h;
            if (str == null) {
                str = rp6Var.I;
            }
            if (str != null) {
                File file = new File(tc4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = gl.c1();
                Bitmap G = ho5.G(str, null, (float) c1.x, (float) c1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                ne2 ne2Var = new ne2(new vyc(file, file, ""), G, false, (byte) 0);
                ne2Var.X1 = this.b;
                ne2Var.a.a = this.c;
                ne2Var.r1 = this.d;
                ne2Var.H1 = false;
                ne2Var.G1 = false;
                ne2Var.p1 = 0.2f;
                ne2Var.g1(this.e);
                ne2Var.K1 = new me2(s12Var, this.f, (byte) 0);
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                bg0Var.e = true;
                this.h.showAsSheet(ne2Var, bg0Var);
                s12Var.dismiss();
            }
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
