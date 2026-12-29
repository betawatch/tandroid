// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm3 b;

    public /* synthetic */ sm3(tm3 tm3Var, byte b) {
        this.a = b;
        this.b = tm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        tm3 tm3Var = this.b;
        switch (b) {
            case 0:
                an3 an3Var = tm3Var.i0;
                Context context = tm3Var.getContext();
                i = ((e) an3Var).currentAccount;
                an3Var.showDialog(new kb6(3, i, null, context, an3Var));
                break;
            default:
                an3 an3Var2 = tm3Var.i0;
                wl3 wl3Var = an3Var2.Q0;
                if (wl3Var != null) {
                    wl3Var.dismiss();
                    an3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}
