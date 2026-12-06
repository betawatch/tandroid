// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ wd c;

    public /* synthetic */ cg7(Activity activity, wd wdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = wdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd wdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        wdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        wdVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
