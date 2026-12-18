// default package

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5d implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Intent c;

    public /* synthetic */ r5d(Activity activity, Intent intent, byte b) {
        this.a = b;
        this.b = activity;
        this.c = intent;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Intent intent = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                activity.startActivity(intent);
                break;
            default:
                activity.startActivity(intent);
                break;
        }
    }
}
