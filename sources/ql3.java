// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn3 b;

    public /* synthetic */ ql3(qn3 qn3Var, byte b) {
        this.a = b;
        this.b = qn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = qn3Var.S0;
                if (!bp3Var.P || !bp3Var.C3().H()) {
                    bp3Var.Z4(true, true);
                    break;
                } else {
                    bp3Var.I0.h();
                    break;
                }
                break;
            case 1:
                qn3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                bp3 bp3Var2 = qn3Var.S0;
                i = ((e) bp3Var2).currentAccount;
                bundle.putLong("dialog_id", ztc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                bp3Var2.presentFragment(new uy6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                bp3 bp3Var3 = qn3Var.S0;
                i2 = ((e) bp3Var3).currentAccount;
                bundle2.putLong("dialog_id", ztc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bp3Var3.presentFragment(new uy6(bundle2, null));
                break;
        }
    }
}
