// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hx implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hx(Object obj, byte b) {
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
                    ((cv1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                kt7 kt7Var = (kt7) obj;
                kt7Var.a(this.b);
                kt7Var.postDelayed(this, kt7Var.N);
                break;
        }
    }
}
