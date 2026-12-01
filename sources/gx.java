// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gx implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gx(Object obj, byte b) {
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
                    ((ov1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                ou7 ou7Var = (ou7) obj;
                ou7Var.a(this.b);
                ou7Var.postDelayed(this, ou7Var.N);
                break;
        }
    }
}
