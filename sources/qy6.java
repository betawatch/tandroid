// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy6 b;

    public /* synthetic */ qy6(uy6 uy6Var, byte b) {
        this.a = b;
        this.b = uy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy6 uy6Var = this.b;
        switch (b) {
            case 0:
                uy6Var.i0();
                break;
            default:
                Activity parentActivity = uy6Var.getParentActivity();
                Activity parentActivity2 = uy6Var.getParentActivity();
                ju3 ju3Var = gua.m;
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
