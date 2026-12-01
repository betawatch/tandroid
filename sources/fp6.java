// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp6 b;

    public /* synthetic */ fp6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.a0();
                break;
            default:
                Activity parentActivity = kp6Var.getParentActivity();
                Activity parentActivity2 = kp6Var.getParentActivity();
                bq3 bq3Var = uha.m;
                boolean z = parentActivity2.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false);
                SharedPreferences.Editor edit = parentActivity.getSharedPreferences("shapedetector_conf", 0).edit();
                if (z) {
                    edit.clear();
                } else {
                    edit.putBoolean("learning", true);
                }
                edit.apply();
                break;
        }
    }
}
