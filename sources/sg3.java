// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui3 b;

    public /* synthetic */ sg3(ui3 ui3Var, byte b) {
        this.a = b;
        this.b = ui3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        ui3 ui3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = ui3Var.P0;
                if (!gk3Var.M || !gk3Var.u3().H()) {
                    gk3Var.Q4(true, true);
                    break;
                } else {
                    gk3Var.F0.h();
                    break;
                }
                break;
            case 1:
                ui3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                gk3 gk3Var2 = ui3Var.P0;
                i = ((e) gk3Var2).currentAccount;
                bundle.putLong("dialog_id", wec.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                gk3Var2.presentFragment(new lo6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                gk3 gk3Var3 = ui3Var.P0;
                i2 = ((e) gk3Var3).currentAccount;
                bundle2.putLong("dialog_id", wec.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                gk3Var3.presentFragment(new lo6(bundle2, null));
                break;
        }
    }
}
