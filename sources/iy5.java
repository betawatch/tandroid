// default package

import android.graphics.Bitmap;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iy5 implements y15 {
    public final /* synthetic */ jy5 a;

    public iy5(jy5 jy5Var) {
        this.a = jy5Var;
    }

    @Override // y15
    public final void g(Throwable th) {
        this.a.d.a(qe4.a(2000, th));
    }

    @Override // y15
    public final void onSuccess(Object obj) {
        cx4 cx4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        bx4 bx4Var = new bx4();
        bx4Var.A = bitmap.getHeight();
        bx4Var.z = bitmap.getWidth();
        bx4Var.s = vt7.n("image/raw");
        bx4Var.K = lq2.i;
        cx4 cx4Var2 = new cx4(bx4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            bx4 a = cx4Var2.a();
            a.s = vt7.n("image/jpeg_r");
            cx4Var = new cx4(a);
        } else {
            cx4Var = cx4Var2;
        }
        try {
            this.a.d.g(2, cx4Var2);
            this.a.f.submit(new jn4((Object) this, (Object) bitmap, (Object) cx4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(qe4.a(1000, e));
        }
    }
}
