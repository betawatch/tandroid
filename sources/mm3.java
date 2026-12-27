// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no3 b;

    public /* synthetic */ mm3(no3 no3Var, byte b) {
        this.a = b;
        this.b = no3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        no3 no3Var = this.b;
        switch (b) {
            case 0:
                yp3 yp3Var = no3Var.S0;
                if (!yp3Var.P || !yp3Var.C3().H()) {
                    yp3Var.Z4(true, true);
                    break;
                } else {
                    yp3Var.I0.h();
                    break;
                }
                break;
            case 1:
                no3Var.S0.I0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                yp3 yp3Var2 = no3Var.S0;
                i = ((e) yp3Var2).currentAccount;
                bundle.putLong("dialog_id", aee.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                yp3Var2.presentFragment(new jz6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                yp3 yp3Var3 = no3Var.S0;
                i2 = ((e) yp3Var3).currentAccount;
                bundle2.putLong("dialog_id", aee.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                yp3Var3.presentFragment(new jz6(bundle2, null));
                break;
        }
    }
}
