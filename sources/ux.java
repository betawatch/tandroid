// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                    ((bw1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                pw7 pw7Var = (pw7) obj;
                pw7Var.a(this.b);
                pw7Var.postDelayed(this, pw7Var.N);
                break;
        }
    }
}
