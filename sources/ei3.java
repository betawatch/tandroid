// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;

    public /* synthetic */ ei3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = gk3Var.P0;
                if (!rl3Var.M || !rl3Var.v3().H()) {
                    rl3Var.R4(true, true);
                    break;
                } else {
                    rl3Var.F0.h();
                    break;
                }
                break;
            case 1:
                gk3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                rl3 rl3Var2 = gk3Var.P0;
                i = ((e) rl3Var2).currentAccount;
                bundle.putLong("dialog_id", ygc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                rl3Var2.presentFragment(new dq6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                rl3 rl3Var3 = gk3Var.P0;
                i2 = ((e) rl3Var3).currentAccount;
                bundle2.putLong("dialog_id", ygc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                rl3Var3.presentFragment(new dq6(bundle2, null));
                break;
        }
    }
}
