// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en3 b;

    public /* synthetic */ sm3(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                en3Var.p(true, false);
                break;
            case 1:
                ws5 ws5Var = en3Var.N;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                en3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                en3Var.c();
                break;
        }
    }
}
