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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qi2 implements s42 {
    public final /* synthetic */ y42 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ ob5 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ck1 f;
    public final /* synthetic */ yk1 h;

    public qi2(y42 y42Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, z6c z6cVar, ob5 ob5Var, long j, ck1 ck1Var, yk1 yk1Var) {
        this.a = y42Var;
        this.b = tL_premium_boostsStatus;
        this.c = z6cVar;
        this.d = ob5Var;
        this.e = j;
        this.f = ck1Var;
        this.h = yk1Var;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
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
                pi2 pi2Var = new pi2(new rid(file, file, ""), H, false, (byte) 0);
                pi2Var.a2 = this.b;
                pi2Var.a.a = this.c;
                pi2Var.u1 = this.d;
                pi2Var.K1 = false;
                pi2Var.J1 = false;
                pi2Var.s1 = 0.2f;
                pi2Var.p1(this.e);
                pi2Var.N1 = new oi2(y42Var, this.f, (byte) 0);
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                wi0Var.e = true;
                this.h.showAsSheet(pi2Var, wi0Var);
                y42Var.dismiss();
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
        pi2 pi2Var = new pi2(obj, null, true, (byte) 1);
        pi2Var.a2 = this.b;
        pi2Var.a.a = this.c;
        pi2Var.u1 = this.d;
        pi2Var.p1(this.e);
        pi2Var.N1 = new oi2(this.a, this.f, (byte) 1);
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        wi0Var.e = true;
        this.h.showAsSheet(pi2Var, wi0Var);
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
