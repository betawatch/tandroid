// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe5 b;

    public /* synthetic */ ge5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                qe5Var.finishFragment();
                break;
            case 1:
                qe5Var.s0();
                qe5Var.m0();
                break;
            case 2:
                qe5Var.getClass();
                qe5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                qe5Var.n.postOnAnimation(new ge5(qe5Var, (byte) 1));
                break;
        }
    }
}
