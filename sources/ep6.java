// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;

    public /* synthetic */ ep6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6Var.b0();
                break;
            default:
                Activity parentActivity = jp6Var.getParentActivity();
                Activity parentActivity2 = jp6Var.getParentActivity();
                aq3 aq3Var = vha.m;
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
