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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pe2 implements q12 {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ trb c;
    public final /* synthetic */ o15 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ch1 f;
    public final /* synthetic */ yh1 h;

    public pe2(s12 s12Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, trb trbVar, o15 o15Var, long j, ch1 ch1Var, yh1 yh1Var) {
        this.a = s12Var;
        this.b = tL_premium_boostsStatus;
        this.c = trbVar;
        this.d = o15Var;
        this.e = j;
        this.f = ch1Var;
        this.h = yh1Var;
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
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
                oe2 oe2Var = new oe2(new m0d(file, file, ""), G, false, (byte) 0);
                oe2Var.X1 = this.b;
                oe2Var.a.a = this.c;
                oe2Var.r1 = this.d;
                oe2Var.H1 = false;
                oe2Var.G1 = false;
                oe2Var.p1 = 0.2f;
                oe2Var.g1(this.e);
                oe2Var.K1 = new ne2(s12Var, this.f, (byte) 0);
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                bg0Var.e = true;
                this.h.showAsSheet(oe2Var, bg0Var);
                s12Var.dismiss();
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
        oe2 oe2Var = new oe2(obj, null, true, (byte) 1);
        oe2Var.X1 = this.b;
        oe2Var.a.a = this.c;
        oe2Var.r1 = this.d;
        oe2Var.g1(this.e);
        oe2Var.K1 = new ne2(this.a, this.f, (byte) 1);
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        bg0Var.e = true;
        this.h.showAsSheet(oe2Var, bg0Var);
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
