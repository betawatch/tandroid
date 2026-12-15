// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws6 b;

    public /* synthetic */ rs6(ws6 ws6Var, byte b) {
        this.a = b;
        this.b = ws6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws6 ws6Var = this.b;
        switch (b) {
            case 0:
                ws6Var.c0();
                break;
            default:
                Activity parentActivity = ws6Var.getParentActivity();
                Activity parentActivity2 = ws6Var.getParentActivity();
                tr3 tr3Var = fma.m;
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
