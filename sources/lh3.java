// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj3 b;

    public /* synthetic */ lh3(nj3 nj3Var, byte b) {
        this.a = b;
        this.b = nj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        nj3 nj3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = nj3Var.P0;
                if (!yk3Var.M || !yk3Var.v3().H()) {
                    yk3Var.R4(true, true);
                    break;
                } else {
                    yk3Var.F0.h();
                    break;
                }
                break;
            case 1:
                nj3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                yk3 yk3Var2 = nj3Var.P0;
                i = ((e) yk3Var2).currentAccount;
                bundle.putLong("dialog_id", dgc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                yk3Var2.presentFragment(new jp6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                yk3 yk3Var3 = nj3Var.P0;
                i2 = ((e) yk3Var3).currentAccount;
                bundle2.putLong("dialog_id", dgc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                yk3Var3.presentFragment(new jp6(bundle2, null));
                break;
        }
    }
}
