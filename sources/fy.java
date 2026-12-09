// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                    ((kw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                by7 by7Var = (by7) obj;
                by7Var.a(this.b);
                by7Var.postDelayed(this, by7Var.N);
                break;
        }
    }
}
