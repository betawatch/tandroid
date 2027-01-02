// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ bf c;

    public /* synthetic */ fc7(Activity activity, bf bfVar, byte b) {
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
                        xc4.g(e, true);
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
                    xc4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
