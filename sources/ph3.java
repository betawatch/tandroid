// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;

    public /* synthetic */ ph3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = pj3Var.P0;
                if (!bl3Var.M || !bl3Var.v3().H()) {
                    bl3Var.R4(true, true);
                    break;
                } else {
                    bl3Var.F0.h();
                    break;
                }
                break;
            case 1:
                pj3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                bl3 bl3Var2 = pj3Var.P0;
                i = ((e) bl3Var2).currentAccount;
                bundle.putLong("dialog_id", aec.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                bl3Var2.presentFragment(new co6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                bl3 bl3Var3 = pj3Var.P0;
                i2 = ((e) bl3Var3).currentAccount;
                bundle2.putLong("dialog_id", aec.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bl3Var3.presentFragment(new co6(bundle2, null));
                break;
        }
    }
}
