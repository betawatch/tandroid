// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class q1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bf d;

    public /* synthetic */ q1a(t1a t1aVar, Activity activity, bf bfVar, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = activity;
        this.d = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.d;
        Activity activity = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        bfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    t1aVar.n = false;
                    try {
                        bfVar.dismiss();
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = rf6.M0(R.string.AppName, null);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.V = M0;
                    bfVar2.X = rf6.M0(2131751673, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
