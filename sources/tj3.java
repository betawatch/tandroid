// default package

import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tj3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nf3 b;
    public final /* synthetic */ xc7 c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ tj3(nf3 nf3Var, xc7 xc7Var, boolean z) {
        this.b = nf3Var;
        this.c = xc7Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        xc7 xc7Var = this.c;
        nf3 nf3Var = this.b;
        switch (b) {
            case 0:
                ((dk3) nf3Var.c).presentFragment(z ? new FiltersSetupActivity() : new fg4(xc7Var, null));
                break;
            default:
                ((dk3) nf3Var.c).getMessagesController().b5(xc7Var, !z);
                break;
        }
    }

    public /* synthetic */ tj3(nf3 nf3Var, boolean z, xc7 xc7Var) {
        this.b = nf3Var;
        this.d = z;
        this.c = xc7Var;
    }
}
