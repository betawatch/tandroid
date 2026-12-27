// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ df d;

    public /* synthetic */ qea(uea ueaVar, Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = activity;
        this.d = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        Activity activity = this.c;
        uea ueaVar = this.b;
        switch (b) {
            case 0:
                ueaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    ueaVar.n = false;
                    try {
                        dfVar.dismiss();
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = oo6.M0(R.string.AppName, null);
                    df dfVar2 = alertDialog$Builder.a;
                    dfVar2.V = M0;
                    dfVar2.X = oo6.M0(2131751673, null);
                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
