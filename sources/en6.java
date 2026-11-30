// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn6 b;

    public /* synthetic */ en6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                jn6Var.Z();
                break;
            default:
                Activity parentActivity = jn6Var.getParentActivity();
                Activity parentActivity2 = jn6Var.getParentActivity();
                ep3 ep3Var = kfa.m;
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
