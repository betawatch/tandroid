// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ pd d;

    public /* synthetic */ e3a(h3a h3aVar, Activity activity, pd pdVar, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = activity;
        this.d = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd pdVar = this.d;
        Activity activity = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        pdVar.dismiss();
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
                        pdVar.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = pf6.M0(R.string.AppName, null);
                    pd pdVar2 = alertDialog$Builder.a;
                    pdVar2.S = M0;
                    pdVar2.U = pf6.M0(2131751707, null);
                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
