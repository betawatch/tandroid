// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ux implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ux(Object obj, byte b) {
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
                    ((cw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                fv7 fv7Var = (fv7) obj;
                fv7Var.a(this.b);
                fv7Var.postDelayed(this, fv7Var.N);
                break;
        }
    }
}
