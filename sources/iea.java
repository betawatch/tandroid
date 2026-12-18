// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ee d;

    public /* synthetic */ iea(lea leaVar, Activity activity, ee eeVar, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = activity;
        this.d = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee eeVar = this.d;
        Activity activity = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                leaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        eeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    leaVar.n = false;
                    try {
                        eeVar.dismiss();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = on6.M0(R.string.AppName, null);
                    ee eeVar2 = alertDialog$Builder.a;
                    eeVar2.V = M0;
                    eeVar2.X = on6.M0(2131751709, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
