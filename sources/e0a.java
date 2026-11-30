// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ hd d;

    public /* synthetic */ e0a(h0a h0aVar, Activity activity, hd hdVar, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = activity;
        this.d = hdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        Activity activity = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        hdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    h0aVar.n = false;
                    try {
                        hdVar.dismiss();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = sc6.M0(R.string.AppName, null);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = M0;
                    hdVar2.U = sc6.M0(2131751707, null);
                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
