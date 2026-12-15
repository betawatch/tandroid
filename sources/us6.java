// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs6 b;

    public /* synthetic */ us6(zs6 zs6Var, byte b) {
        this.a = b;
        this.b = zs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zs6 zs6Var = this.b;
        switch (b) {
            case 0:
                zs6Var.c0();
                break;
            default:
                Activity parentActivity = zs6Var.getParentActivity();
                Activity parentActivity2 = zs6Var.getParentActivity();
                ur3 ur3Var = ima.m;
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
