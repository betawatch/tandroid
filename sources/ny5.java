// default package

import android.graphics.Bitmap;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ny5 implements c25 {
    public final /* synthetic */ oy5 a;

    public ny5(oy5 oy5Var) {
        this.a = oy5Var;
    }

    @Override // c25
    public final void g(Throwable th) {
        this.a.d.a(ve4.a(2000, th));
    }

    @Override // c25
    public final void onSuccess(Object obj) {
        gx4 gx4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        fx4 fx4Var = new fx4();
        fx4Var.A = bitmap.getHeight();
        fx4Var.z = bitmap.getWidth();
        fx4Var.s = lt7.n("image/raw");
        fx4Var.K = rq2.i;
        gx4 gx4Var2 = new gx4(fx4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            fx4 a = gx4Var2.a();
            a.s = lt7.n("image/jpeg_r");
            gx4Var = new gx4(a);
        } else {
            gx4Var = gx4Var2;
        }
        try {
            this.a.d.g(2, gx4Var2);
            this.a.f.submit(new on4((Object) this, (Object) bitmap, (Object) gx4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(ve4.a(1000, e));
        }
    }
}
