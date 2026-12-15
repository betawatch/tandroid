// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ de d;

    public /* synthetic */ l6a(p6a p6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.n = false;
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
                    p6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fi6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = fi6.M0(2131751709, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
