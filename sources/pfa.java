// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfa b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ df d;

    public /* synthetic */ pfa(tfa tfaVar, Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = activity;
        this.d = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        Activity activity = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                tfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    tfaVar.n = false;
                    try {
                        dfVar.dismiss();
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qo6.M0(R.string.AppName, null);
                    df dfVar2 = alertDialog$Builder.a;
                    dfVar2.V = M0;
                    dfVar2.X = qo6.M0(2131751673, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
