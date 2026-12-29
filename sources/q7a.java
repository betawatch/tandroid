// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class q7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ze d;

    public /* synthetic */ q7a(t7a t7aVar, Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = activity;
        this.d = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        Activity activity = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    t7aVar.n = false;
                    try {
                        zeVar.dismiss();
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fj6.M0(R.string.AppName, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = fj6.M0(2131751673, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
