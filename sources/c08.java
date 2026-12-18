// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e08 b;
    public final /* synthetic */ long c;

    public /* synthetic */ c08(e08 e08Var, long j, byte b) {
        this.a = b;
        this.b = e08Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        e08 e08Var = this.b;
        switch (b) {
            case 0:
                e08Var.a.presentFragment(zw1.ka(j));
                break;
            case 1:
                e08Var.a.presentFragment(ProfileActivity.i3(j));
                break;
            default:
                pz7 pz7Var = e08Var.a;
                Activity parentActivity = pz7Var.getParentActivity();
                int i = j6c.oj;
                f6c f6cVar = e08Var.b;
                w41 v = d51.v(parentActivity, pz7Var, null, 1, this.c, 1, j6c.u0(i, f6cVar), j6c.u0(j6c.qj, f6cVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
