// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ qd d;

    public /* synthetic */ e3a(h3a h3aVar, Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = activity;
        this.d = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.d;
        Activity activity = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    h3aVar.n = false;
                    try {
                        qdVar.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qf6.M0(R.string.AppName, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M0;
                    qdVar2.U = qf6.M0(2131751707, null);
                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
