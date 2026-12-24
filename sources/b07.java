// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f07 b;

    public /* synthetic */ b07(f07 f07Var, byte b) {
        this.a = b;
        this.b = f07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f07 f07Var = this.b;
        switch (b) {
            case 0:
                f07Var.i0();
                break;
            default:
                Activity parentActivity = f07Var.getParentActivity();
                Activity parentActivity2 = f07Var.getParentActivity();
                qv3 qv3Var = wva.m;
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
