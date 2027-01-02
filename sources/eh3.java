// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh3 b;

    public /* synthetic */ eh3(fh3 fh3Var, byte b) {
        this.a = b;
        this.b = fh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh3 fh3Var = this.b;
        switch (b) {
            case 0:
                xi3 xi3Var = fh3Var.f0;
                ValueAnimator valueAnimator = xi3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                xi3Var.o0 = null;
                break;
            default:
                fh3Var.x = false;
                fh3Var.invalidate();
                break;
        }
    }
}
