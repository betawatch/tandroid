// default package

import android.app.Activity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ie c;

    public /* synthetic */ kd7(Activity activity, ie ieVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = ieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie ieVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        ieVar.dismiss();
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        ieVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
