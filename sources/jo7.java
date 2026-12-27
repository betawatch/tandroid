// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ df c;

    public /* synthetic */ jo7(Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        dfVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
