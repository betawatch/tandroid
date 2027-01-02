// default package

import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ly implements Runnable {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ly(Object obj, byte b) {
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
                    ((ku1) obj).presentFragment(new NotificationsSettingsActivity());
                    break;
                }
                break;
            default:
                gt7 gt7Var = (gt7) obj;
                gt7Var.a(this.b);
                gt7Var.postDelayed(this, gt7Var.Q);
                break;
        }
    }
}
