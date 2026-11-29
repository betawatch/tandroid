// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ie d;

    public /* synthetic */ m0a(p0a p0aVar, Activity activity, ie ieVar, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = activity;
        this.d = ieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie ieVar = this.d;
        Activity activity = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        ieVar.dismiss();
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    p0aVar.n = false;
                    try {
                        ieVar.dismiss();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = nd6.M0(R.string.AppName, null);
                    ie ieVar2 = alertDialog$Builder.a;
                    ieVar2.S = M0;
                    ieVar2.U = nd6.M0(2131751683, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
