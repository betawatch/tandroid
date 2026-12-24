// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo3 b;

    public /* synthetic */ um3(vo3 vo3Var, byte b) {
        this.a = b;
        this.b = vo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = vo3Var.S0;
                if (!gq3Var.P || !gq3Var.C3().H()) {
                    gq3Var.Z4(true, true);
                    break;
                } else {
                    gq3Var.I0.h();
                    break;
                }
                break;
            case 1:
                vo3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                gq3 gq3Var2 = vo3Var.S0;
                i = ((e) gq3Var2).currentAccount;
                bundle.putLong("dialog_id", hwc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                gq3Var2.presentFragment(new f07(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                gq3 gq3Var3 = vo3Var.S0;
                i2 = ((e) gq3Var3).currentAccount;
                bundle2.putLong("dialog_id", hwc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                gq3Var3.presentFragment(new f07(bundle2, null));
                break;
        }
    }
}
