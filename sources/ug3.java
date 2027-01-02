// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh3 b;

    public /* synthetic */ ug3(gh3 gh3Var, byte b) {
        this.a = b;
        this.b = gh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gh3 gh3Var = this.b;
        switch (b) {
            case 0:
                gh3Var.p(true, false);
                break;
            case 1:
                yh5 yh5Var = gh3Var.N;
                if (yh5Var != null) {
                    yh5Var.f(true);
                }
                gh3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                gh3Var.c();
                break;
        }
    }
}
