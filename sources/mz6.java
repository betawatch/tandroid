// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz6 b;

    public /* synthetic */ mz6(qz6 qz6Var, byte b) {
        this.a = b;
        this.b = qz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz6 qz6Var = this.b;
        switch (b) {
            case 0:
                qz6Var.i0();
                break;
            default:
                Activity parentActivity = qz6Var.getParentActivity();
                Activity parentActivity2 = qz6Var.getParentActivity();
                ov3 ov3Var = wua.m;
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
