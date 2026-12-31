// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;

    public /* synthetic */ gq6(jq6 jq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                jq6Var.i0();
                break;
            default:
                Activity parentActivity = jq6Var.getParentActivity();
                Activity parentActivity2 = jq6Var.getParentActivity();
                uq3 uq3Var = pga.m;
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
