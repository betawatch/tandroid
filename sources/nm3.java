// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo3 b;

    public /* synthetic */ nm3(oo3 oo3Var, byte b) {
        this.a = b;
        this.b = oo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        oo3 oo3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var = oo3Var.S0;
                if (!zp3Var.P || !zp3Var.C3().H()) {
                    zp3Var.Z4(true, true);
                    break;
                } else {
                    zp3Var.I0.h();
                    break;
                }
                break;
            case 1:
                oo3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                zp3 zp3Var2 = oo3Var.S0;
                i = ((e) zp3Var2).currentAccount;
                bundle.putLong("dialog_id", mfe.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                zp3Var2.presentFragment(new xz6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                zp3 zp3Var3 = oo3Var.S0;
                i2 = ((e) zp3Var3).currentAccount;
                bundle2.putLong("dialog_id", mfe.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                zp3Var3.presentFragment(new xz6(bundle2, null));
                break;
        }
    }
}
