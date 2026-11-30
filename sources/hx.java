// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                cs7 cs7Var = (cs7) obj;
                cs7Var.a(this.b);
                cs7Var.postDelayed(this, cs7Var.N);
                break;
        }
    }
}
