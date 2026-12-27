// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;
    public final /* synthetic */ long c;

    public /* synthetic */ k18(m18 m18Var, long j, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                m18Var.a.presentFragment(rx1.ra(j));
                break;
            case 1:
                m18Var.a.presentFragment(ProfileActivity.m3(j));
                break;
            default:
                y08 y08Var = m18Var.a;
                Activity parentActivity = y08Var.getParentActivity();
                int i = ord.oj;
                krd krdVar = m18Var.b;
                q51 v = x51.v(parentActivity, y08Var, null, 1, this.c, 1, ord.u0(i, krdVar), ord.u0(ord.qj, krdVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
