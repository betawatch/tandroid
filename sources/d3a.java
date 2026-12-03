// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ pd d;

    public /* synthetic */ d3a(g3a g3aVar, Activity activity, pd pdVar, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = activity;
        this.d = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd pdVar = this.d;
        Activity activity = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                g3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        pdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    g3aVar.n = false;
                    try {
                        pdVar.dismiss();
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = of6.M0(R.string.AppName, null);
                    pd pdVar2 = alertDialog$Builder.a;
                    pdVar2.S = M0;
                    pdVar2.U = of6.M0(2131751707, null);
                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
