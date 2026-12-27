// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fz implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fz(Object obj, byte b) {
        this.a = b;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b = false;
                break;
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((rx1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                c68 c68Var = (c68) obj;
                c68Var.a(this.b);
                c68Var.postDelayed(this, c68Var.Q);
                break;
        }
    }
}
