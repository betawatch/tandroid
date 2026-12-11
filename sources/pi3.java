// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk3 b;

    public /* synthetic */ pi3(pk3 pk3Var, byte b) {
        this.a = b;
        this.b = pk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = pk3Var.P0;
                if (!am3Var.M || !am3Var.v3().H()) {
                    am3Var.S4(true, true);
                    break;
                } else {
                    am3Var.F0.h();
                    break;
                }
                break;
            case 1:
                pk3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                am3 am3Var2 = pk3Var.P0;
                i = ((e) am3Var2).currentAccount;
                bundle.putLong("dialog_id", djc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                am3Var2.presentFragment(new zr6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                am3 am3Var3 = pk3Var.P0;
                i2 = ((e) am3Var3).currentAccount;
                bundle2.putLong("dialog_id", djc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                am3Var3.presentFragment(new zr6(bundle2, null));
                break;
        }
    }
}
