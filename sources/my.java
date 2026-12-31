// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class my implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ my(Object obj, byte b) {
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
                    ((wu1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                vv7 vv7Var = (vv7) obj;
                vv7Var.a(this.b);
                vv7Var.postDelayed(this, vv7Var.Q);
                break;
        }
    }
}
