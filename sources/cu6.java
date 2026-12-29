// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu6 b;

    public /* synthetic */ cu6(gu6 gu6Var, byte b) {
        this.a = b;
        this.b = gu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gu6 gu6Var = this.b;
        switch (b) {
            case 0:
                gu6Var.j0();
                break;
            default:
                Activity parentActivity = gu6Var.getParentActivity();
                Activity parentActivity2 = gu6Var.getParentActivity();
                ks3 ks3Var = ana.m;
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
