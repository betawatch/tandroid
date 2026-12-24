// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                    ((yx1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                h68 h68Var = (h68) obj;
                h68Var.a(this.b);
                h68Var.postDelayed(this, h68Var.Q);
                break;
        }
    }
}
