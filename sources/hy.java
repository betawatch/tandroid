// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hy implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hy(Object obj, byte b) {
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
                    ((zw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                s48 s48Var = (s48) obj;
                s48Var.a(this.b);
                s48Var.postDelayed(this, s48Var.Q);
                break;
        }
    }
}
