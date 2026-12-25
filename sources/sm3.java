// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to3 b;

    public /* synthetic */ sm3(to3 to3Var, byte b) {
        this.a = b;
        this.b = to3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        to3 to3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = to3Var.S0;
                if (!eq3Var.P || !eq3Var.C3().H()) {
                    eq3Var.Z4(true, true);
                    break;
                } else {
                    eq3Var.I0.h();
                    break;
                }
                break;
            case 1:
                to3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                eq3 eq3Var2 = to3Var.S0;
                i = ((e) eq3Var2).currentAccount;
                bundle.putLong("dialog_id", yuc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                eq3Var2.presentFragment(new qz6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                eq3 eq3Var3 = to3Var.S0;
                i2 = ((e) eq3Var3).currentAccount;
                bundle2.putLong("dialog_id", yuc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                eq3Var3.presentFragment(new qz6(bundle2, null));
                break;
        }
    }
}
