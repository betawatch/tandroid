// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fy implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fy(Object obj, byte b) {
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
                    ((gw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                oy7 oy7Var = (oy7) obj;
                oy7Var.a(this.b);
                oy7Var.postDelayed(this, oy7Var.N);
                break;
        }
    }
}
