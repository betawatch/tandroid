// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ze d;

    public /* synthetic */ u5a(y5a y5aVar, Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = activity;
        this.d = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        Activity activity = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    y5aVar.n = false;
                    try {
                        zeVar.dismiss();
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(R.string.AppName, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = ki6.M0(2131751673, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
