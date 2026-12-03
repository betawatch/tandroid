// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk3 b;

    public /* synthetic */ fi3(hk3 hk3Var, byte b) {
        this.a = b;
        this.b = hk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var = hk3Var.P0;
                if (!sl3Var.M || !sl3Var.v3().H()) {
                    sl3Var.R4(true, true);
                    break;
                } else {
                    sl3Var.F0.h();
                    break;
                }
                break;
            case 1:
                hk3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                sl3 sl3Var2 = hk3Var.P0;
                i = ((e) sl3Var2).currentAccount;
                bundle.putLong("dialog_id", ygc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                sl3Var2.presentFragment(new eq6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                sl3 sl3Var3 = hk3Var.P0;
                i2 = ((e) sl3Var3).currentAccount;
                bundle2.putLong("dialog_id", ygc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                sl3Var3.presentFragment(new eq6(bundle2, null));
                break;
        }
    }
}
