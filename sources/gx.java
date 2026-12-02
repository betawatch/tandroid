// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                pu7 pu7Var = (pu7) obj;
                pu7Var.a(this.b);
                pu7Var.postDelayed(this, pu7Var.N);
                break;
        }
    }
}
