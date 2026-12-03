// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tx implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tx(Object obj, byte b) {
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
                ev7 ev7Var = (ev7) obj;
                ev7Var.a(this.b);
                ev7Var.postDelayed(this, ev7Var.N);
                break;
        }
    }
}
