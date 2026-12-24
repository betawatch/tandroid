// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ de d;

    public /* synthetic */ n8a(q8a q8aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    q8aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = wi6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = wi6.M0(2131751706, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
