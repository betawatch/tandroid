// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ey implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ey(Object obj, byte b) {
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
                    ((hw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                ox7 ox7Var = (ox7) obj;
                ox7Var.a(this.b);
                ox7Var.postDelayed(this, ox7Var.N);
                break;
        }
    }
}
