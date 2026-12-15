// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;

    public /* synthetic */ bj3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = cl3Var.P0;
                if (!nm3Var.M || !nm3Var.v3().H()) {
                    nm3Var.S4(true, true);
                    break;
                } else {
                    nm3Var.F0.h();
                    break;
                }
                break;
            case 1:
                cl3Var.P0.F0.j(0L);
                break;
            case 2:
                Bundle bundle = new Bundle();
                nm3 nm3Var2 = cl3Var.P0;
                i = ((e) nm3Var2).currentAccount;
                bundle.putLong("dialog_id", wkc.h(i).e());
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                bundle.putInt("start_from", 9);
                nm3Var2.presentFragment(new us6(bundle, null));
                break;
            default:
                Bundle bundle2 = new Bundle();
                nm3 nm3Var3 = cl3Var.P0;
                i2 = ((e) nm3Var3).currentAccount;
                bundle2.putLong("dialog_id", wkc.h(i2).e());
                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                nm3Var3.presentFragment(new us6(bundle2, null));
                break;
        }
    }
}
