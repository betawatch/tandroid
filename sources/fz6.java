// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz6 b;

    public /* synthetic */ fz6(jz6 jz6Var, byte b) {
        this.a = b;
        this.b = jz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz6 jz6Var = this.b;
        switch (b) {
            case 0:
                jz6Var.j0();
                break;
            default:
                Activity parentActivity = jz6Var.getParentActivity();
                Activity parentActivity2 = jz6Var.getParentActivity();
                jv3 jv3Var = oua.m;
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
