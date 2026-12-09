// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ de d;

    public /* synthetic */ p5a(t5a t5aVar, Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = activity;
        this.d = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        Activity activity = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                t5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    t5aVar.n = false;
                    try {
                        deVar.dismiss();
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = kh6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = kh6.M0(2131751708, null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
