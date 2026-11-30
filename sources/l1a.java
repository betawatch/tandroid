// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ id d;

    public /* synthetic */ l1a(o1a o1aVar, Activity activity, id idVar, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = activity;
        this.d = idVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id idVar = this.d;
        Activity activity = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        idVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    o1aVar.n = false;
                    try {
                        idVar.dismiss();
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xd6.M0(R.string.AppName, null);
                    id idVar2 = alertDialog$Builder.a;
                    idVar2.S = M0;
                    idVar2.U = xd6.M0(2131751707, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
