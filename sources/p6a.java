// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ de d;

    public /* synthetic */ p6a(t6a t6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    t6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ii6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = ii6.M0(2131751709, null);
                    alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
