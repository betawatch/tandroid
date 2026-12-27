// default package

import android.graphics.Bitmap;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gy5 implements x15 {
    public final /* synthetic */ hy5 a;

    public gy5(hy5 hy5Var) {
        this.a = hy5Var;
    }

    @Override // x15
    public final void g(Throwable th) {
        this.a.d.a(pe4.a(2000, th));
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        bx4 bx4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        ax4 ax4Var = new ax4();
        ax4Var.A = bitmap.getHeight();
        ax4Var.z = bitmap.getWidth();
        ax4Var.s = ht7.n("image/raw");
        ax4Var.K = kq2.i;
        bx4 bx4Var2 = new bx4(ax4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            ax4 a = bx4Var2.a();
            a.s = ht7.n("image/jpeg_r");
            bx4Var = new bx4(a);
        } else {
            bx4Var = bx4Var2;
        }
        try {
            this.a.d.g(2, bx4Var2);
            this.a.f.submit(new in4((Object) this, (Object) bitmap, (Object) bx4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(pe4.a(1000, e));
        }
    }
}
