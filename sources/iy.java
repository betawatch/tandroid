// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iy implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iy(Object obj, byte b) {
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
                    ((zv1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                ns7 ns7Var = (ns7) obj;
                ns7Var.a(this.b);
                ns7Var.postDelayed(this, ns7Var.N);
                break;
        }
    }
}
