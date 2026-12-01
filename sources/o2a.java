// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hd d;

    public /* synthetic */ o2a(r2a r2aVar, Activity activity, hd hdVar, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = activity;
        this.d = hdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        Activity activity = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    r2aVar.n = false;
                    try {
                        hdVar.dismiss();
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ue6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M0;
                    hdVar2.U = ue6.M0(2131751707, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
