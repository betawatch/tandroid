// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do6 b;

    public /* synthetic */ ao6(do6 do6Var, byte b) {
        this.a = b;
        this.b = do6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do6 do6Var = this.b;
        switch (b) {
            case 0:
                do6Var.h0();
                break;
            default:
                Activity parentActivity = do6Var.getParentActivity();
                Activity parentActivity2 = do6Var.getParentActivity();
                lp3 lp3Var = bca.m;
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
