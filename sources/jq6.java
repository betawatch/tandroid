// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq6 b;

    public /* synthetic */ jq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                pq6Var.b0();
                break;
            default:
                Activity parentActivity = pq6Var.getParentActivity();
                Activity parentActivity2 = pq6Var.getParentActivity();
                wq3 wq3Var = sja.m;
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
