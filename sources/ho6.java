// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo6 b;

    public /* synthetic */ ho6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.a0();
                break;
            default:
                Activity parentActivity = lo6Var.getParentActivity();
                Activity parentActivity2 = lo6Var.getParentActivity();
                hp3 hp3Var = qga.m;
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
