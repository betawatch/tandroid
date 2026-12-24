// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                    ((zv1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                uz7 uz7Var = (uz7) obj;
                uz7Var.a(this.b);
                uz7Var.postDelayed(this, uz7Var.N);
                break;
        }
    }
}
