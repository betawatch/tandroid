// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ qd d;

    public /* synthetic */ l4a(p4a p4aVar, Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = activity;
        this.d = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        Activity activity = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                p4aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    p4aVar.n = false;
                    try {
                        qdVar.dismiss();
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ag6.M0(R.string.AppName, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M0;
                    qdVar2.U = ag6.M0(2131751707, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
