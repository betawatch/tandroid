// default package

import android.graphics.Bitmap;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qn5 implements pt4 {
    public final /* synthetic */ rn5 a;

    public qn5(rn5 rn5Var) {
        this.a = rn5Var;
    }

    @Override // pt4
    public final void m0(Throwable th) {
        this.a.d.a(j74.a(2000, th));
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        wo4 wo4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        vo4 vo4Var = new vo4();
        vo4Var.A = bitmap.getHeight();
        vo4Var.z = bitmap.getWidth();
        vo4Var.s = ch7.n("image/raw");
        vo4Var.K = nl2.i;
        wo4 wo4Var2 = new wo4(vo4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            vo4 a = wo4Var2.a();
            a.s = ch7.n("image/jpeg_r");
            wo4Var = new wo4(a);
        } else {
            wo4Var = wo4Var2;
        }
        try {
            this.a.d.g(2, wo4Var2);
            this.a.f.submit(new pf4((Object) this, (Object) bitmap, (Object) wo4Var, (byte) 26));
        } catch (RuntimeException e) {
            this.a.d.a(j74.a(1000, e));
        }
    }
}
