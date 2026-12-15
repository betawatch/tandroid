// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs6 b;

    public /* synthetic */ ss6(xs6 xs6Var, byte b) {
        this.a = b;
        this.b = xs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xs6 xs6Var = this.b;
        switch (b) {
            case 0:
                xs6Var.c0();
                break;
            default:
                Activity parentActivity = xs6Var.getParentActivity();
                Activity parentActivity2 = xs6Var.getParentActivity();
                ur3 ur3Var = gma.m;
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
