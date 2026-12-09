// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ de c;

    public /* synthetic */ ih7(Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        deVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
