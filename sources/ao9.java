// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp9 b;
    public final /* synthetic */ kl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ ao9(dp9 dp9Var, kl0 kl0Var, int i, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = kl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View I1;
        byte b = this.a;
        int i = this.d;
        kl0 kl0Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                I1 = kl0Var != null ? dp9Var.I1(kl0Var) : null;
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(Math.min(i, zs9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                I1 = kl0Var != null ? dp9Var.I1(kl0Var) : null;
                if (I1 instanceof zs9) {
                    zs9 zs9Var2 = (zs9) I1;
                    zs9Var2.A();
                    zs9Var2.getEditText().setSelection(Math.min(i, zs9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View I12 = dp9Var.I1(kl0Var);
                if (I12 instanceof zs9) {
                    zs9 zs9Var3 = (zs9) I12;
                    zs9Var3.A();
                    zs9Var3.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View I13 = dp9Var.I1(kl0Var);
                if (I13 instanceof zs9) {
                    zs9 zs9Var4 = (zs9) I13;
                    zs9Var4.A();
                    zs9Var4.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View I14 = dp9Var.I1(kl0Var);
                if (I14 instanceof zs9) {
                    zs9 zs9Var5 = (zs9) I14;
                    zs9Var5.A();
                    zs9Var5.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View I15 = dp9Var.I1(kl0Var);
                if (I15 instanceof zs9) {
                    zs9 zs9Var6 = (zs9) I15;
                    zs9Var6.A();
                    zs9Var6.getEditText().setSelection(Math.max(0, Math.min(i, zs9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
