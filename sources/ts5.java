// default package

import android.graphics.Bitmap;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ts5 implements yx4 {
    public final /* synthetic */ us5 a;

    public ts5(us5 us5Var) {
        this.a = us5Var;
    }

    @Override // yx4
    public final void h(Throwable th) {
        this.a.d.a(bb4.a(2000, th));
    }

    @Override // yx4
    public final void onSuccess(Object obj) {
        dt4 dt4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        ct4 ct4Var = new ct4();
        ct4Var.A = bitmap.getHeight();
        ct4Var.z = bitmap.getWidth();
        ct4Var.s = sm7.n("image/raw");
        ct4Var.K = wn2.i;
        dt4 dt4Var2 = new dt4(ct4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            ct4 a = dt4Var2.a();
            a.s = sm7.n("image/jpeg_r");
            dt4Var = new dt4(a);
        } else {
            dt4Var = dt4Var2;
        }
        try {
            this.a.d.g(2, dt4Var2);
            this.a.f.submit(new rj4((Object) this, (Object) bitmap, (Object) dt4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(bb4.a(1000, e));
        }
    }
}
