// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hz implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hz(Object obj, byte b) {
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
                    ((wx1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                t58 t58Var = (t58) obj;
                t58Var.a(this.b);
                t58Var.postDelayed(this, t58Var.Q);
                break;
        }
    }
}
