// default package

import android.app.Activity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ pd c;

    public /* synthetic */ jf7(Activity activity, pd pdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd pdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        pdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        pdVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
