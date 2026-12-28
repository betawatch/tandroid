// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qy implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qy(Object obj, byte b) {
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
                    ((yv1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                wy7 wy7Var = (wy7) obj;
                wy7Var.a(this.b);
                wy7Var.postDelayed(this, wy7Var.Q);
                break;
        }
    }
}
