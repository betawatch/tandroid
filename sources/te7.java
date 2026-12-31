// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class te7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ bf c;

    public /* synthetic */ te7(Activity activity, bf bfVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        bfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        bfVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
