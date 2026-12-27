// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz6 b;

    public /* synthetic */ tz6(xz6 xz6Var, byte b) {
        this.a = b;
        this.b = xz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xz6 xz6Var = this.b;
        switch (b) {
            case 0:
                xz6Var.j0();
                break;
            default:
                Activity parentActivity = xz6Var.getParentActivity();
                Activity parentActivity2 = xz6Var.getParentActivity();
                kv3 kv3Var = ova.m;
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
