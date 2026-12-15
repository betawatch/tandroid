// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us6 b;

    public /* synthetic */ ps6(us6 us6Var, byte b) {
        this.a = b;
        this.b = us6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        us6 us6Var = this.b;
        switch (b) {
            case 0:
                us6Var.c0();
                break;
            default:
                Activity parentActivity = us6Var.getParentActivity();
                Activity parentActivity2 = us6Var.getParentActivity();
                rr3 rr3Var = cma.m;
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
