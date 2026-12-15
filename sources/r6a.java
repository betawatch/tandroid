// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ de d;

    public /* synthetic */ r6a(v6a v6aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.n = false;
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
                    v6aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = ki6.M0(2131751709, null);
                    alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
