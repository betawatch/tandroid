// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;

    public /* synthetic */ bl3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = cl3Var.i0;
                Context context = cl3Var.getContext();
                i = ((e) jl3Var).currentAccount;
                jl3Var.showDialog(new z76(3, i, null, context, jl3Var));
                break;
            default:
                jl3 jl3Var2 = cl3Var.i0;
                gk3 gk3Var = jl3Var2.Q0;
                if (gk3Var != null) {
                    gk3Var.dismiss();
                    jl3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}
