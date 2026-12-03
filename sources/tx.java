// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                fv7 fv7Var = (fv7) obj;
                fv7Var.a(this.b);
                fv7Var.postDelayed(this, fv7Var.N);
                break;
        }
    }
}
