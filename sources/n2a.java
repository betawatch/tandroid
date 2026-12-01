// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hd d;

    public /* synthetic */ n2a(q2a q2aVar, Activity activity, hd hdVar, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = activity;
        this.d = hdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        Activity activity = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                q2aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    q2aVar.n = false;
                    try {
                        hdVar.dismiss();
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ve6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M0;
                    hdVar2.U = ve6.M0(2131751707, null);
                    alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
