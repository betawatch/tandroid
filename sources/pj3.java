// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql3 b;

    public /* synthetic */ pj3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = ql3Var.S0;
                if (!zm3Var.P || !zm3Var.C3().H()) {
                    zm3Var.Z4(true, true);
                    break;
                } else {
                    zm3Var.I0.h();
                    break;
                }
                break;
            case 1:
                ql3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                zm3 zm3Var2 = ql3Var.S0;
                i = ((e) zm3Var2).currentAccount;
                bundle.putLong("dialog_id", b6f.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                zm3Var2.presentFragment(new zs6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                zm3 zm3Var3 = ql3Var.S0;
                i2 = ((e) zm3Var3).currentAccount;
                bundle2.putLong("dialog_id", b6f.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                zm3Var3.presentFragment(new zs6(bundle2, null));
                break;
        }
    }
}
