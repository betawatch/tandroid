// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq6 b;

    public /* synthetic */ pq6(vq6 vq6Var, byte b) {
        this.a = b;
        this.b = vq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                vq6Var.b0();
                break;
            default:
                Activity parentActivity = vq6Var.getParentActivity();
                Activity parentActivity2 = vq6Var.getParentActivity();
                br3 br3Var = dka.m;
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
